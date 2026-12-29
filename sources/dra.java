// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dra implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dra(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 15;
        byte b3 = 16;
        byte b4 = 23;
        byte b5 = 25;
        byte b6 = 27;
        byte b7 = 28;
        byte b8 = 17;
        byte b9 = 2;
        byte b10 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nm.h3(new uka(obj, (Object) tL_error, (Object) tLObject, (byte) 4));
                break;
            case 1:
                nm.h3(new o1b(tLObject, (fq9) obj, b2));
                break;
            case 2:
                nm.h3(new o1b((y6b) obj, tLObject, b8));
                break;
            case 3:
                cab cabVar = (cab) obj;
                if (mob.d(psb.b, tLObject)) {
                    cn7.c0(cabVar.l1).p1(new ArrayList(Arrays.asList(cabVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 4:
                nm.h3(new sdb((StickersActivity) obj, (byte) 1));
                break;
            case 5:
                nm.h3(new uka((meb) obj, tL_error, tLObject, b6));
                break;
            case 6:
                nm.h3(new o1b((xw1) obj, tL_error, b5));
                break;
            case 7:
                nm.h3(new qwa((jjb) obj, b4));
                break;
            case 8:
                nm.h3(new o1b(obj, (Object) tLObject, (byte) 26));
                break;
            case 9:
                nm.h3(new o1b((lfb) obj, tLObject, b7));
                break;
            case 10:
                nm.h3(new ufb((fib) obj, tLObject, b2));
                break;
            case 11:
                nm.h3(new ufb((uib) obj, tLObject, b3));
                break;
            case 12:
                eve eveVar = (eve) obj;
                if (tL_error == null) {
                    dfd dfdVar = (dfd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < dfdVar.chats.size(); i++) {
                        bxb bxbVar = dfdVar.chats.get(i);
                        int currentTime = (eveVar.getConnectionsManager().getCurrentTime() - dfdVar.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? fj6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? fj6.G(currentTime / 30, "Months", new Object[0]) : fj6.G(currentTime / 365, "Years", new Object[0]);
                        if (qe2.n0(bxbVar)) {
                            arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                        } else if (qe2.T(bxbVar)) {
                            arrayList.add(fj6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(fj6.a0("InactiveChatSignature", null, 2131748853, fj6.G(bxbVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    nm.h3(new bfb((Object) eveVar, (Object) arrayList, (Object) dfdVar, (byte) 18));
                    break;
                }
                break;
            case 13:
                wwe wweVar = (wwe) obj;
                if (tLObject != null) {
                    wweVar.getMessagesController().d4((y1d) tLObject, false);
                    break;
                } else {
                    wweVar.getClass();
                    break;
                }
            case 14:
                rze rzeVar = (rze) obj;
                if (tLObject != null) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7.w1(rzeVar.e).d4(y1dVar, false);
                    if (!y1dVar.chats.isEmpty()) {
                        nm.i3(new lne((Object) rzeVar, (Object) y1dVar, (byte) 12), 1000L);
                        break;
                    }
                }
                break;
            case 15:
                nm.h3(new lne((h2f) obj, tLObject, b3));
                break;
            case 16:
                x4f x4fVar = (x4f) obj;
                x4fVar.getClass();
                nm.h3(new bfb(b4, x4fVar, tL_error, tLObject));
                break;
            case 17:
                int i2 = UndoView.m0;
                nm.h3(new lne((UndoView) obj, tLObject, b5));
                break;
            case 18:
                nm.h3(new lne((q8f) obj, tLObject, b6));
                break;
            case 19:
                t9f t9fVar = (t9f) obj;
                t9fVar.getClass();
                nm.h3(new lne(t9fVar, tLObject, b7));
                break;
            case 20:
                x9f x9fVar = (x9f) obj;
                x9fVar.getClass();
                nm.h3(new lne((Object) x9fVar, (Object) tLObject, (byte) 29));
                break;
            case 21:
                nm.h3(new jaf((naf) obj, tLObject, b10));
                break;
            case 22:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 23:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 24:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                nm.h3(new wvf(wallpapersListActivity, (byte) 3));
                break;
            case 25:
                pxf pxfVar = (pxf) obj;
                if (tLObject != null) {
                    nm.h3(new jxf(pxfVar, tLObject, b9));
                    break;
                }
                break;
            case 26:
                nm.h3(new jxf((dzf) obj, tLObject, (byte) 7));
                break;
            default:
                nm.h3(new jxf(tLObject, (y1g) obj, b8));
                break;
        }
    }
}

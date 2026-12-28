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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kpa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kpa(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 11;
        byte b4 = 23;
        byte b5 = 2;
        byte b6 = 25;
        byte b7 = 21;
        byte b8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nm.h3(new xna((lpa) obj, tL_error, tLObject, b5));
                break;
            case 1:
                nm.h3(new r0b(tLObject, (mo9) obj, b2));
                break;
            case 2:
                nm.h3(new r0b(obj, (Object) tLObject, (byte) 12));
                break;
            case 3:
                j8b j8bVar = (j8b) obj;
                if (emb.d(hqb.b, tLObject)) {
                    xl7.b0(j8bVar.l1).o1(new ArrayList(Arrays.asList(j8bVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 4:
                nm.h3(new zbb((StickersActivity) obj, (byte) 1));
                break;
            case 5:
                nm.h3(new xna((tcb) obj, tL_error, tLObject, b6));
                break;
            case 6:
                nm.h3(new r0b(obj, (Object) tL_error, (byte) 20));
                break;
            case 7:
                nm.h3(new zya((ohb) obj, b7));
                break;
            case 8:
                nm.h3(new r0b((rdb) obj, tLObject, b7));
                break;
            case 9:
                nm.h3(new r0b((sdb) obj, tLObject, b4));
                break;
            case 10:
                nm.h3(new oeb((kgb) obj, tLObject, b2));
                break;
            case 11:
                nm.h3(new oeb((zgb) obj, tLObject, b3));
                break;
            case 12:
                dse dseVar = (dse) obj;
                if (tL_error == null) {
                    jcd jcdVar = (jcd) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jcdVar.chats.size(); i++) {
                        tub tubVar = jcdVar.chats.get(i);
                        int currentTime = (dseVar.getConnectionsManager().getCurrentTime() - jcdVar.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? ki6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ki6.G(currentTime / 30, "Months", new Object[0]) : ki6.G(currentTime / 365, "Years", new Object[0]);
                        if (pe2.n0(tubVar)) {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                        } else if (pe2.T(tubVar)) {
                            arrayList.add(ki6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(ki6.a0("InactiveChatSignature", null, 2131748853, ki6.G(tubVar.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    nm.h3(new pdb(dseVar, arrayList, jcdVar, (byte) 16));
                    break;
                }
                break;
            case 13:
                tte tteVar = (tte) obj;
                if (tLObject != null) {
                    tteVar.getMessagesController().f4((ezc) tLObject, false);
                    break;
                } else {
                    tteVar.getClass();
                    break;
                }
            case 14:
                nwe nweVar = (nwe) obj;
                if (tLObject != null) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(nweVar.e).f4(ezcVar, false);
                    if (!ezcVar.chats.isEmpty()) {
                        nm.i3(new joe((Object) nweVar, (Object) ezcVar, (byte) 7), 1000L);
                        break;
                    }
                }
                break;
            case 15:
                nm.h3(new joe((yye) obj, tLObject, b3));
                break;
            case 16:
                f1f f1fVar = (f1f) obj;
                f1fVar.getClass();
                nm.h3(new pdb(f1fVar, tL_error, tLObject, b7));
                break;
            case 17:
                int i2 = UndoView.m0;
                nm.h3(new joe(obj, (Object) tLObject, (byte) 19));
                break;
            case 18:
                nm.h3(new joe((z4f) obj, tLObject, b7));
                break;
            case 19:
                b6f b6fVar = (b6f) obj;
                b6fVar.getClass();
                nm.h3(new joe((Object) b6fVar, (Object) tLObject, (byte) 22));
                break;
            case 20:
                f6f f6fVar = (f6f) obj;
                f6fVar.getClass();
                nm.h3(new joe(f6fVar, tLObject, b4));
                break;
            case 21:
                nm.h3(new joe(obj, (Object) tLObject, (byte) 24));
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
                nm.h3(new ehf(wallpapersListActivity, b6));
                break;
            case 25:
                ttf ttfVar = (ttf) obj;
                if (tLObject != null) {
                    nm.h3(new qkf(ttfVar, tLObject, b6));
                    break;
                }
                break;
            case 26:
                nm.h3(new gvf((hvf) obj, tLObject, b8));
                break;
            default:
                nm.h3(new gvf(tLObject, (eyf) obj));
                break;
        }
    }
}

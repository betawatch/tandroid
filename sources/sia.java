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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sia implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sia(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 11;
        byte b4 = 23;
        byte b5 = 22;
        byte b6 = 25;
        byte b7 = 2;
        byte b8 = 21;
        byte b9 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                an.h3(new wz9((uia) obj, tLObject, (byte) 27));
                break;
            case 1:
                an.h3(new hxa((iza) obj, tL_error, tLObject, b7));
                break;
            case 2:
                an.h3(new uab(tLObject, (sw9) obj, b2));
                break;
            case 3:
                an.h3(new uab(obj, (Object) tLObject, (byte) 12));
                break;
            case 4:
                oib oibVar = (oib) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ms7.b0(oibVar.l1).o1(new ArrayList(Arrays.asList(oibVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 5:
                an.h3(new imb((StickersActivity) obj, (byte) 1));
                break;
            case 6:
                an.h3(new hxa((cnb) obj, tL_error, tLObject, b6));
                break;
            case 7:
                an.h3(new uab(obj, (Object) tL_error, (byte) 20));
                break;
            case 8:
                an.h3(new ubb(obj, (byte) 18));
                break;
            case 9:
                an.h3(new uab((bob) obj, tLObject, b8));
                break;
            case 10:
                an.h3(new uab((cob) obj, tLObject, b4));
                break;
            case 11:
                an.h3(new yob((vqb) obj, tLObject, b2));
                break;
            case 12:
                an.h3(new yob((lrb) obj, tLObject, b3));
                break;
            case 13:
                rzd rzdVar = (rzd) obj;
                if (tL_error == null) {
                    blc blcVar = (blc) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < blcVar.chats.size(); i++) {
                        TLRPC.Chat chat = blcVar.chats.get(i);
                        int currentTime = (rzdVar.getConnectionsManager().getCurrentTime() - blcVar.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? oo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? oo6.G(currentTime / 30, "Months", new Object[0]) : oo6.G(currentTime / 365, "Years", new Object[0]);
                        if (xg2.n0(chat)) {
                            arrayList.add(oo6.a0("InactiveChatSignature", null, 2131748853, oo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (xg2.T(chat)) {
                            arrayList.add(oo6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(oo6.a0("InactiveChatSignature", null, 2131748853, oo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    an.h3(new znb(rzdVar, arrayList, blcVar, (byte) 16));
                    break;
                }
                break;
            case 14:
                h1e h1eVar = (h1e) obj;
                if (tLObject != null) {
                    h1eVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    h1eVar.getClass();
                    break;
                }
            case 15:
                z3e z3eVar = (z3e) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7.w1(z3eVar.e).f4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        an.i3(new vvd((Object) z3eVar, (Object) updates, (byte) 7), 1000L);
                        break;
                    }
                }
                break;
            case 16:
                an.h3(new vvd((o6e) obj, tLObject, b3));
                break;
            case 17:
                a9e a9eVar = (a9e) obj;
                a9eVar.getClass();
                an.h3(new znb(a9eVar, tL_error, tLObject, b8));
                break;
            case 18:
                int i2 = UndoView.m0;
                an.h3(new vvd(obj, (Object) tLObject, (byte) 19));
                break;
            case 19:
                an.h3(new vvd((vce) obj, tLObject, b8));
                break;
            case 20:
                aee aeeVar = (aee) obj;
                aeeVar.getClass();
                an.h3(new vvd(aeeVar, tLObject, b5));
                break;
            case 21:
                eee eeeVar = (eee) obj;
                eeeVar.getClass();
                an.h3(new vvd(eeeVar, tLObject, b4));
                break;
            case 22:
                an.h3(new vvd(obj, (Object) tLObject, (byte) 24));
                break;
            case 23:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 24:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 25:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                an.h3(new xpe(wallpapersListActivity, b5));
                break;
            case 26:
                u1f u1fVar = (u1f) obj;
                if (tLObject != null) {
                    an.h3(new pse(u1fVar, tLObject, b6));
                    break;
                }
                break;
            case 27:
                an.h3(new h3f((i3f) obj, tLObject, b9));
                break;
            default:
                an.h3(new h3f(tLObject, (f6f) obj));
                break;
        }
    }
}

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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class aja implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aja(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 12;
        byte b3 = 21;
        byte b4 = 20;
        byte b5 = 22;
        byte b6 = 25;
        byte b7 = 2;
        byte b8 = 24;
        byte b9 = 11;
        byte b10 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new qy9((cja) obj, tLObject, (byte) 28));
                break;
            case 1:
                cn.g3(new pxa((pza) obj, tL_error, tLObject, b7));
                break;
            case 2:
                cn.g3(new xab(tLObject, (yw9) obj, b9));
                break;
            case 3:
                cn.g3(new xab(obj, (Object) tLObject, (byte) 13));
                break;
            case 4:
                vib vibVar = (vib) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    qs7.a0(vibVar.l1).n1(new ArrayList(Arrays.asList(vibVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 5:
                cn.g3(new pmb((StickersActivity) obj, (byte) 1));
                break;
            case 6:
                cn.g3(new pxa((jnb) obj, tL_error, tLObject, b6));
                break;
            case 7:
                cn.g3(new xab((wy1) obj, tL_error, b3));
                break;
            case 8:
                cn.g3(new gab((jsb) obj, b4));
                break;
            case 9:
                cn.g3(new xab((iob) obj, tLObject, b5));
                break;
            case 10:
                cn.g3(new xab((job) obj, tLObject, b8));
                break;
            case 11:
                cn.g3(new epb((crb) obj, tLObject, b9));
                break;
            case 12:
                cn.g3(new epb((srb) obj, tLObject, b2));
                break;
            case 13:
                qgc qgcVar = (qgc) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_messages_inactiveChats.chats.size(); i++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                        int currentTime = (qgcVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? uo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? uo6.G(currentTime / 30, "Months", new Object[0]) : uo6.G(currentTime / 365, "Years", new Object[0]);
                        if (fh2.n0(chat)) {
                            arrayList.add(uo6.a0("InactiveChatSignature", null, 2131748853, uo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (fh2.T(chat)) {
                            arrayList.add(uo6.a0("InactiveChannelSignature", null, 2131748854, G));
                        } else {
                            arrayList.add(uo6.a0("InactiveChatSignature", null, 2131748853, uo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    cn.g3(new gob(qgcVar, arrayList, tL_messages_inactiveChats, (byte) 16));
                    break;
                }
                break;
            case 14:
                gic gicVar = (gic) obj;
                if (tLObject != null) {
                    gicVar.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    gicVar.getClass();
                    break;
                }
            case 15:
                ykc ykcVar = (ykc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(ykcVar.e).e4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cn.h3(new wbc((Object) ykcVar, (Object) updates, (byte) 8), 1000L);
                        break;
                    }
                }
                break;
            case 16:
                cn.g3(new wbc((onc) obj, tLObject, b2));
                break;
            case 17:
                zpc zpcVar = (zpc) obj;
                zpcVar.getClass();
                cn.g3(new gob(zpcVar, tL_error, tLObject, b3));
                break;
            case 18:
                int i2 = UndoView.m0;
                cn.g3(new wbc((UndoView) obj, tLObject, b4));
                break;
            case 19:
                cn.g3(new wbc((utc) obj, tLObject, b5));
                break;
            case 20:
                yuc yucVar = (yuc) obj;
                yucVar.getClass();
                cn.g3(new wbc((Object) yucVar, (Object) tLObject, (byte) 23));
                break;
            case 21:
                cvc cvcVar = (cvc) obj;
                cvcVar.getClass();
                cn.g3(new wbc(cvcVar, tLObject, b8));
                break;
            case 22:
                cn.g3(new wbc((svc) obj, tLObject, b6));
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
                cn.g3(new z5d(wallpapersListActivity, b8));
                break;
            case 26:
                tid tidVar = (tid) obj;
                if (tLObject != null) {
                    cn.g3(new l9d(tidVar, tLObject, (byte) 26));
                    break;
                }
                break;
            case 27:
                cn.g3(new xjd((hkd) obj, tLObject, b10));
                break;
            default:
                cn.g3(new xjd(tLObject, (fnd) obj, b9));
                break;
        }
    }
}

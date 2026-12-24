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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aka implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aka(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 15;
        byte b3 = 17;
        byte b4 = 16;
        byte b5 = 3;
        byte b6 = 2;
        byte b7 = 26;
        byte b8 = 28;
        Object obj = this.b;
        switch (b) {
            case 0:
                cn.g3(new aha((cka) obj, tLObject, b6));
                break;
            case 1:
                cn.g3(new sta((p0b) obj, tL_error, tLObject, b5));
                break;
            case 2:
                cn.g3(new abb(tLObject, (fz9) obj, b2));
                break;
            case 3:
                cn.g3(new abb((pgb) obj, tLObject, b3));
                break;
            case 4:
                ujb ujbVar = (ujb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    et7.a0(ujbVar.l1).n1(new ArrayList(Arrays.asList(ujbVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 5:
                cn.g3(new onb((StickersActivity) obj, (byte) 1));
                break;
            case 6:
                cn.g3(new sta((iob) obj, tL_error, tLObject, b7));
                break;
            case 7:
                cn.g3(new abb(obj, (Object) tL_error, (byte) 25));
                break;
            case 8:
                cn.g3(new adb(obj, (byte) 18));
                break;
            case 9:
                cn.g3(new abb((hpb) obj, tLObject, b7));
                break;
            case 10:
                cn.g3(new abb((ipb) obj, tLObject, b8));
                break;
            case 11:
                cn.g3(new rpb((bsb) obj, tLObject, b2));
                break;
            case 12:
                cn.g3(new rpb((qsb) obj, tLObject, b4));
                break;
            case 13:
                aic aicVar = (aic) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_messages_inactiveChats.chats.size(); i++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                        int currentTime = (aicVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? xo6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? xo6.G(currentTime / 30, "Months", new Object[0]) : xo6.G(currentTime / 365, "Years", new Object[0]);
                        if (hh2.n0(chat)) {
                            arrayList.add(xo6.a0("InactiveChatSignature", null, 2131748850, xo6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (hh2.T(chat)) {
                            arrayList.add(xo6.a0("InactiveChannelSignature", null, 2131748851, G));
                        } else {
                            arrayList.add(xo6.a0("InactiveChatSignature", null, 2131748850, xo6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    cn.g3(new fpb(aicVar, arrayList, tL_messages_inactiveChats, b3));
                    break;
                }
                break;
            case 14:
                qjc qjcVar = (qjc) obj;
                if (tLObject != null) {
                    qjcVar.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    qjcVar.getClass();
                    break;
                }
            case 15:
                imc imcVar = (imc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(imcVar.e).d4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cn.h3(new y9c((Object) imcVar, (Object) updates, (byte) 12), 1000L);
                        break;
                    }
                }
                break;
            case 16:
                cn.g3(new y9c((voc) obj, tLObject, b4));
                break;
            case 17:
                irc ircVar = (irc) obj;
                ircVar.getClass();
                cn.g3(new fpb((byte) 22, (Object) ircVar, (Object) tL_error, tLObject));
                break;
            case 18:
                int i2 = UndoView.m0;
                cn.g3(new y9c(obj, (Object) tLObject, (byte) 24));
                break;
            case 19:
                cn.g3(new y9c((dvc) obj, tLObject, b7));
                break;
            case 20:
                hwc hwcVar = (hwc) obj;
                hwcVar.getClass();
                cn.g3(new y9c((Object) hwcVar, (Object) tLObject, (byte) 27));
                break;
            case 21:
                lwc lwcVar = (lwc) obj;
                lwcVar.getClass();
                cn.g3(new y9c(lwcVar, tLObject, b8));
                break;
            case 22:
                cn.g3(new y9c(obj, (Object) tLObject, (byte) 29));
                break;
            case 23:
                cn.g3(new fpb(obj, (Object) tLObject, (Object) tL_error, (byte) 23));
                break;
            case 24:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 25:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 26:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                cn.g3(new g8d(wallpapersListActivity, (byte) 21));
                break;
            case 27:
                ckd ckdVar = (ckd) obj;
                if (tLObject != null) {
                    cn.g3(new a9d(ckdVar, tLObject, b8));
                    break;
                }
                break;
            case 28:
                cn.g3(new ykd((qld) obj, tLObject, b5));
                break;
            default:
                cn.g3(new ykd(tLObject, (nod) obj, (byte) 13));
                break;
        }
    }
}

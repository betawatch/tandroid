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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mca implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mca(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 11;
        byte b3 = 14;
        byte b4 = 20;
        byte b5 = 7;
        byte b6 = 2;
        byte b7 = 12;
        byte b8 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.g3(new ay9((oca) obj, tLObject, b4));
                break;
            case 1:
                bm.g3(new dra((zsa) obj, tL_error, tLObject, b8));
                break;
            case 2:
                bm.g3(new c7b(tLObject, (gr9) obj, b8));
                break;
            case 3:
                bm.g3(new c7b(obj, (Object) tLObject, (byte) 3));
                break;
            case 4:
                wbb wbbVar = (wbb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    en7.a0(wbbVar.i1).n1(new ArrayList(Arrays.asList(wbbVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 5:
                bm.g3(new tfb((StickersActivity) obj, (byte) 1));
                break;
            case 6:
                bm.g3(new dra(obj, (Object) tL_error, (Object) tLObject, (byte) 24));
                break;
            case 7:
                bm.g3(new c7b((xw1) obj, tL_error, b2));
                break;
            case 8:
                bm.g3(new mcb((mlb) obj, b5));
                break;
            case 9:
                bm.g3(new c7b((mhb) obj, tLObject, b7));
                break;
            case 10:
                bm.g3(new c7b((nhb) obj, tLObject, b3));
                break;
            case 11:
                bm.g3(new ijb((hkb) obj, tLObject, b8));
                break;
            case 12:
                bm.g3(new ijb((vkb) obj, tLObject, b6));
                break;
            case 13:
                cac cacVar = (cac) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < tL_messages_inactiveChats.chats.size(); i++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i);
                        int currentTime = (cacVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i).intValue()) / 86400;
                        String G = currentTime < 30 ? wi6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? wi6.G(currentTime / 30, "Months", new Object[0]) : wi6.G(currentTime / 365, "Years", new Object[0]);
                        if (bf2.n0(chat)) {
                            arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(wi6.a0("InactiveChannelSignature", null, 2131748884, G));
                        } else {
                            arrayList.add(wi6.a0("InactiveChatSignature", null, 2131748883, wi6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.g3(new djb(cacVar, arrayList, tL_messages_inactiveChats, (byte) 15));
                    break;
                }
                break;
            case 14:
                sbc sbcVar = (sbc) obj;
                if (tLObject != null) {
                    sbcVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    sbcVar.getClass();
                    break;
                }
            case 15:
                kec kecVar = (kec) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(kecVar.e).b4(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.h3(new ijb((Object) kecVar, (Object) updates, (byte) 28), 1000L);
                        break;
                    }
                }
                break;
            case 16:
                bm.g3(new pfc((qgc) obj, tLObject, b8));
                break;
            case 17:
                cjc cjcVar = (cjc) obj;
                cjcVar.getClass();
                bm.g3(new djb(cjcVar, tL_error, tLObject, (byte) 19));
                break;
            case 18:
                int i2 = UndoView.j0;
                bm.g3(new pfc((UndoView) obj, tLObject, (byte) 9));
                break;
            case 19:
                bm.g3(new pfc((vmc) obj, tLObject, b2));
                break;
            case 20:
                znc zncVar = (znc) obj;
                zncVar.getClass();
                bm.g3(new pfc(zncVar, tLObject, b7));
                break;
            case 21:
                doc docVar = (doc) obj;
                docVar.getClass();
                bm.g3(new pfc(docVar, tLObject, (byte) 13));
                break;
            case 22:
                bm.g3(new pfc((toc) obj, tLObject, b3));
                break;
            case 23:
                bm.g3(new djb((cpc) obj, tLObject, tL_error, b4));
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
                bm.g3(new j6d(wallpapersListActivity, b5));
                break;
            case 27:
                nad nadVar = (nad) obj;
                if (tLObject != null) {
                    bm.g3(new c5d(nadVar, tLObject, b7));
                    break;
                }
                break;
            case 28:
                bm.g3(new c5d((bcd) obj, tLObject, (byte) 17));
                break;
            default:
                bm.g3(new c5d(tLObject, (yed) obj, (byte) 27));
                break;
        }
    }
}

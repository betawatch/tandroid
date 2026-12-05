// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lt9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 22;
        byte b3 = 12;
        byte b4 = 10;
        byte b5 = 6;
        byte b6 = 9;
        byte b7 = 21;
        byte b8 = 20;
        byte b9 = 2;
        byte b10 = 1;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                pl.e3(new hi9((nt9) obj, tLObject, b3));
                break;
            case 1:
                pl.e3(new ts9((ot9) obj, tLObject, tL_error, b10));
                break;
            case 2:
                uw9 uw9Var = (uw9) obj;
                int i2 = uw9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    kh7.s1(i2).k4(groupcall.users, false);
                    kh7.s1(i2).d4(groupcall.chats, false);
                    if (uw9Var.P != null && !uw9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (uh3.n(groupcall.participants.get(i).peer) == uw9Var.b) {
                                    uw9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = uw9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = uw9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = uw9.J(tL_groupCallParticipantVideo);
                            uw9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, uw9Var.Q, uh3.n(uw9Var.y.peer));
                            pl.e3(new hi9(uw9Var, uw9Var.y.video.endpoint, b2));
                            break;
                        } else {
                            pl.e3(new ow9(uw9Var, b9));
                            break;
                        }
                    }
                }
                break;
            case 3:
                pl.e3(new r3a((k8a) obj, tLObject, b5));
                break;
            case 4:
                pl.e3(new ts9((qoa) obj, tL_error, tLObject, b2));
                break;
            case 5:
                pl.e3(new pza(tLObject, (pw9) obj, b4));
                break;
            case 6:
                pl.e3(new pza((f4b) obj, tLObject, b3));
                break;
            case 7:
                k7b k7bVar = (k7b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ak7.a0(k7bVar.i1).l1(new ArrayList(Arrays.asList(k7bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 8:
                pl.e3(new fbb((StickersActivity) obj, (byte) 1));
                break;
            case 9:
                pl.e3(new mza(obj, (Object) tL_error, (Object) tLObject, (byte) 13));
                break;
            case 10:
                pl.e3(new pza((yw1) obj, tL_error, b8));
                break;
            case 11:
                pl.e3(new icb((rgb) obj, b9));
                break;
            case 12:
                pl.e3(new pza((adb) obj, tLObject, b7));
                break;
            case 13:
                pl.e3(new pza(obj, (Object) tLObject, (byte) 23));
                break;
            case 14:
                pl.e3(new xdb((lfb) obj, tLObject, b6));
                break;
            case 15:
                pl.e3(new xdb((agb) obj, tLObject, b4));
                break;
            case 16:
                o4c o4cVar = (o4c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (o4cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? ag6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? ag6.G(currentTime / 30, "Months", new Object[0]) : ag6.G(currentTime / 365, "Years", new Object[0]);
                        if (ne2.n0(chat)) {
                            arrayList.add(ag6.a0("InactiveChatSignature", null, 2131748957, ag6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ne2.T(chat)) {
                            arrayList.add(ag6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(ag6.a0("InactiveChatSignature", null, 2131748957, ag6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    pl.e3(new hyb((Object) o4cVar, (Object) arrayList, (Object) tL_messages_inactiveChats, (byte) 4));
                    break;
                }
                break;
            case 17:
                e6c e6cVar = (e6c) obj;
                if (tLObject != null) {
                    e6cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    e6cVar.getClass();
                    break;
                }
            case 18:
                x8c x8cVar = (x8c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kh7.s1(x8cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        pl.f3(new q0c(x8cVar, updates, b5), 1000L);
                        break;
                    }
                }
                break;
            case 19:
                pl.e3(new q0c((dbc) obj, tLObject, b6));
                break;
            case 20:
                pdc pdcVar = (pdc) obj;
                pdcVar.getClass();
                pl.e3(new hyb((Object) pdcVar, tL_error, (Object) tLObject, (byte) 8));
                break;
            case 21:
                int i4 = UndoView.j0;
                pl.e3(new q0c(obj, (Object) tLObject, (byte) 17));
                break;
            case 22:
                nic nicVar = (nic) obj;
                nicVar.getClass();
                pl.e3(new q0c((Object) nicVar, (Object) tLObject, (byte) 19));
                break;
            case 23:
                ric ricVar = (ric) obj;
                ricVar.getClass();
                pl.e3(new q0c(ricVar, tLObject, b8));
                break;
            case 24:
                pl.e3(new q0c((ijc) obj, tLObject, b7));
                break;
            case 25:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 26:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 27:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                pl.e3(new nnc(wallpapersListActivity, (byte) 29));
                break;
            case 28:
                h4d h4dVar = (h4d) obj;
                if (tLObject != null) {
                    pl.e3(new ixc(h4dVar, tLObject, (byte) 15));
                    break;
                }
                break;
            default:
                pl.e3(new ixc((w5d) obj, tLObject, b8));
                break;
        }
    }
}

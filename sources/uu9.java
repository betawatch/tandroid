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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uu9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 22;
        byte b3 = 20;
        byte b4 = 19;
        byte b5 = 8;
        byte b6 = 2;
        byte b7 = 1;
        byte b8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new zt9((vu9) obj, tLObject, tL_error, b7));
                break;
            case 1:
                cy9 cy9Var = (cy9) obj;
                int i = cy9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    xi7.s1(i).k4(groupcall.users, false);
                    xi7.s1(i).d4(groupcall.chats, false);
                    if (cy9Var.P != null && !cy9Var.w) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (gi3.n(groupcall.participants.get(i2).peer) == cy9Var.b) {
                                    cy9Var.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = cy9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = cy9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = cy9.J(tL_groupCallParticipantVideo);
                            cy9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, cy9Var.Q, gi3.n(cy9Var.y.peer));
                            bm.f3(new wx9(cy9Var, cy9Var.y.video.endpoint, b8));
                            break;
                        } else {
                            bm.f3(new vx9(cy9Var, b6));
                            break;
                        }
                    }
                }
                break;
            case 2:
                bm.f3(new wx9(obj, (Object) tLObject, (byte) 14));
                break;
            case 3:
                bm.f3(new zt9((xpa) obj, tL_error, tLObject, b2));
                break;
            case 4:
                bm.f3(new fqa(tLObject, (xx9) obj, b3));
                break;
            case 5:
                bm.f3(new fqa((j5b) obj, tLObject, b2));
                break;
            case 6:
                p8b p8bVar = (p8b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    ml7.a0(p8bVar.i1).l1(new ArrayList(Arrays.asList(p8bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                bm.f3(new jcb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                bm.f3(new n0b(obj, (Object) tL_error, (Object) tLObject, (byte) 13));
                break;
            case 9:
                bm.f3(new xdb((hx1) obj, tL_error, b8));
                break;
            case 10:
                bm.f3(new n7b((vhb) obj, b5));
                break;
            case 11:
                bm.f3(new xdb((feb) obj, tLObject, b7));
                break;
            case 12:
                bm.f3(new xdb((geb) obj, tLObject, (byte) 3));
                break;
            case 13:
                bm.f3(new xdb((pgb) obj, tLObject, b4));
                break;
            case 14:
                bm.f3(new xdb((ehb) obj, tLObject, b3));
                break;
            case 15:
                p5c p5cVar = (p5c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (p5cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? kh6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? kh6.G(currentTime / 30, "Months", new Object[0]) : kh6.G(currentTime / 365, "Years", new Object[0]);
                        if (we2.n0(chat)) {
                            arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (we2.T(chat)) {
                            arrayList.add(kh6.a0("InactiveChannelSignature", null, 2131748950, G));
                        } else {
                            arrayList.add(kh6.a0("InactiveChatSignature", null, 2131748949, kh6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new izb((Object) p5cVar, (Object) arrayList, (Object) tL_messages_inactiveChats, (byte) 4));
                    break;
                }
                break;
            case 16:
                f7c f7cVar = (f7c) obj;
                if (tLObject != null) {
                    f7cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    f7cVar.getClass();
                    break;
                }
            case 17:
                x9c x9cVar = (x9c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    xi7.s1(x9cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new rqb((Object) x9cVar, (Object) updates, (byte) 16), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                bm.f3(new rqb((dcc) obj, tLObject, b4));
                break;
            case 19:
                oec oecVar = (oec) obj;
                oecVar.getClass();
                bm.f3(new izb((Object) oecVar, tL_error, (Object) tLObject, b5));
                break;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new rqb(obj, (Object) tLObject, (byte) 27));
                break;
            case 21:
                njc njcVar = (njc) obj;
                njcVar.getClass();
                bm.f3(new rqb((Object) njcVar, (Object) tLObject, (byte) 29));
                break;
            case 22:
                sjc sjcVar = (sjc) obj;
                sjcVar.getClass();
                bm.f3(new rjc(sjcVar, tLObject, b8));
                break;
            case 23:
                bm.f3(new rjc((ikc) obj, tLObject, b7));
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
                bm.f3(new e2d(wallpapersListActivity, (byte) 5));
                break;
            case 27:
                j5d j5dVar = (j5d) obj;
                if (tLObject != null) {
                    bm.f3(new gwc(j5dVar, tLObject, (byte) 25));
                    break;
                }
                break;
            case 28:
                bm.f3(new w6d((x6d) obj, tLObject, b8));
                break;
            default:
                bm.f3(new w6d(tLObject, (r9d) obj));
                break;
        }
    }
}

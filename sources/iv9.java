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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class iv9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 12;
        byte b3 = 29;
        byte b4 = 28;
        byte b5 = 6;
        byte b6 = 10;
        byte b7 = 9;
        byte b8 = 2;
        byte b9 = 1;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                nv9 nv9Var = (nv9) obj;
                int i2 = nv9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ah7.s1(i2).k4(groupcall.users, false);
                    ah7.s1(i2).d4(groupcall.chats, false);
                    if (nv9Var.P != null && !nv9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (vh3.n(groupcall.participants.get(i).peer) == nv9Var.b) {
                                    nv9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = nv9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = nv9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = nv9.J(tL_groupCallParticipantVideo);
                            nv9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, nv9Var.Q, vh3.n(nv9Var.y.peer));
                            pl.e3(new zo9(nv9Var, nv9Var.y.video.endpoint, b2));
                            break;
                        } else {
                            pl.e3(new hv9(nv9Var, b8));
                            break;
                        }
                    }
                }
                break;
            case 1:
                pl.e3(new zo9((c7a) obj, tLObject, (byte) 26));
                break;
            case 2:
                pl.e3(new is9(obj, tL_error, tLObject, (byte) 21));
                break;
            case 3:
                pl.e3(new kca(tLObject, (bn9) obj, b3));
                break;
            case 4:
                pl.e3(new p2b((t2b) obj, tLObject, b9));
                break;
            case 5:
                w5b w5bVar = (w5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    pj7.a0(w5bVar.i1).l1(new ArrayList(Arrays.asList(w5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 6:
                pl.e3(new s9b((StickersActivity) obj, (byte) 1));
                break;
            case 7:
                pl.e3(new jya(obj, (Object) tL_error, (Object) tLObject, (byte) 11));
                break;
            case 8:
                pl.e3(new p2b((zw1) obj, tL_error, b7));
                break;
            case 9:
                pl.e3(new doa(obj, (byte) 27));
                break;
            case 10:
                pl.e3(new p2b((lbb) obj, tLObject, b6));
                break;
            case 11:
                pl.e3(new p2b((mbb) obj, tLObject, b2));
                break;
            case 12:
                pl.e3(new p2b((wdb) obj, tLObject, b4));
                break;
            case 13:
                pl.e3(new p2b((meb) obj, tLObject, b3));
                break;
            case 14:
                a3c a3cVar = (a3c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (a3cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? qf6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? qf6.G(currentTime / 30, "Months", new Object[0]) : qf6.G(currentTime / 365, "Years", new Object[0]);
                        if (oe2.n0(chat)) {
                            arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (oe2.T(chat)) {
                            arrayList.add(qf6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(qf6.a0("InactiveChatSignature", null, 2131748957, qf6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    pl.e3(new tyb(a3cVar, arrayList, tL_messages_inactiveChats, b8));
                    break;
                }
                break;
            case 15:
                q4c q4cVar = (q4c) obj;
                if (tLObject != null) {
                    q4cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    q4cVar.getClass();
                    break;
                }
            case 16:
                j7c j7cVar = (j7c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ah7.s1(j7cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        pl.f3(new ieb((Object) j7cVar, (Object) updates, (byte) 25), 1000L);
                        break;
                    }
                }
                break;
            case 17:
                pl.e3(new ieb((p9c) obj, tLObject, b4));
                break;
            case 18:
                acc accVar = (acc) obj;
                accVar.getClass();
                pl.e3(new tyb(b5, accVar, tL_error, tLObject));
                break;
            case 19:
                int i4 = UndoView.j0;
                pl.e3(new cac((UndoView) obj, tLObject, b5));
                break;
            case 20:
                ygc ygcVar = (ygc) obj;
                ygcVar.getClass();
                pl.e3(new cac(ygcVar, tLObject, (byte) 8));
                break;
            case 21:
                chc chcVar = (chc) obj;
                chcVar.getClass();
                pl.e3(new cac(chcVar, tLObject, b7));
                break;
            case 22:
                pl.e3(new cac((thc) obj, tLObject, b6));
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
                pl.e3(new hqc(wallpapersListActivity, (byte) 24));
                break;
            case 26:
                s2d s2dVar = (s2d) obj;
                if (tLObject != null) {
                    pl.e3(new qzc(s2dVar, tLObject, (byte) 4));
                    break;
                }
                break;
            case 27:
                pl.e3(new qzc((h4d) obj, tLObject, b7));
                break;
            default:
                pl.e3(new qzc(tLObject, (b7d) obj, (byte) 20));
                break;
        }
    }
}

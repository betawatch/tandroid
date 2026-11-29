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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qs9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 24;
        byte b4 = 6;
        byte b5 = 25;
        byte b6 = 2;
        byte b7 = 5;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                vs9 vs9Var = (vs9) obj;
                int i2 = vs9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ye7.t1(i2).k4(groupcall.users, false);
                    ye7.t1(i2).d4(groupcall.chats, false);
                    if (vs9Var.P != null && !vs9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (fh3.n(groupcall.participants.get(i).peer) == vs9Var.b) {
                                    vs9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = vs9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = vs9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = vs9.J(tL_groupCallParticipantVideo);
                            vs9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, vs9Var.Q, fh3.n(vs9Var.y.peer));
                            hm.c3(new op9(vs9Var, vs9Var.y.video.endpoint, b2));
                            break;
                        } else {
                            hm.c3(new ps9(vs9Var, b6));
                            break;
                        }
                    }
                }
                break;
            case 1:
                hm.c3(new op9((k4a) obj, tLObject, (byte) 22));
                break;
            case 2:
                hm.c3(new cu9(obj, (Object) tL_error, (Object) tLObject, (byte) 15));
                break;
            case 3:
                hm.c3(new naa(tLObject, (kk9) obj, b5));
                break;
            case 4:
                hm.c3(new naa(obj, (Object) tLObject, (byte) 27));
                break;
            case 5:
                y2b y2bVar = (y2b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    nh7.a0(y2bVar.m1).k1(new ArrayList(Arrays.asList(y2bVar.F1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 6:
                hm.c3(new u6b((StickersActivity) obj, (byte) 1));
                break;
            case 7:
                hm.c3(new kza((p7b) obj, tL_error, tLObject, b7));
                break;
            case 8:
                hm.c3(new e5b((xw1) obj, tL_error, b7));
                break;
            case 9:
                hm.c3(new mma((hcb) obj, b5));
                break;
            case 10:
                hm.c3(new e5b((n8b) obj, tLObject, b4));
                break;
            case 11:
                hm.c3(new e5b((o8b) obj, tLObject, b2));
                break;
            case 12:
                hm.c3(new e5b((zab) obj, tLObject, b3));
                break;
            case 13:
                hm.c3(new e5b((pbb) obj, tLObject, b5));
                break;
            case 14:
                b0c b0cVar = (b0c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (b0cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? nd6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? nd6.G(currentTime / 30, "Months", new Object[0]) : nd6.G(currentTime / 365, "Years", new Object[0]);
                        if (de2.n0(chat)) {
                            arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (de2.T(chat)) {
                            arrayList.add(nd6.a0("InactiveChannelSignature", null, 2131748934, G));
                        } else {
                            arrayList.add(nd6.a0("InactiveChatSignature", null, 2131748933, nd6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    hm.c3(new kza(b0cVar, arrayList, tL_messages_inactiveChats, (byte) 26));
                    break;
                }
                break;
            case 15:
                s1c s1cVar = (s1c) obj;
                if (tLObject != null) {
                    s1cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    s1cVar.getClass();
                    break;
                }
            case 16:
                m4c m4cVar = (m4c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7.t1(m4cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        hm.d3(new wbb((Object) m4cVar, (Object) updates, (byte) 21), 1000L);
                        break;
                    }
                }
                break;
            case 17:
                hm.c3(new wbb((s6c) obj, tLObject, b3));
                break;
            case 18:
                d9c d9cVar = (d9c) obj;
                d9cVar.getClass();
                hm.c3(new c9c(d9cVar, tL_error, tLObject, objArr == true ? 1 : 0));
                break;
            case 19:
                int i4 = UndoView.j0;
                hm.c3(new mac((UndoView) obj, tLObject, b6));
                break;
            case 20:
                aec aecVar = (aec) obj;
                aecVar.getClass();
                hm.c3(new mac(aecVar, tLObject, (byte) 4));
                break;
            case 21:
                eec eecVar = (eec) obj;
                eecVar.getClass();
                hm.c3(new mac(eecVar, tLObject, b7));
                break;
            case 22:
                hm.c3(new mac((uec) obj, tLObject, b4));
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
                hm.c3(new boc(wallpapersListActivity, (byte) 20));
                break;
            case 26:
                izc izcVar = (izc) obj;
                if (tLObject != null) {
                    hm.c3(new hzc(izcVar, tLObject, objArr2 == true ? 1 : 0));
                    break;
                }
                break;
            case 27:
                hm.c3(new hzc((x0d) obj, tLObject, b7));
                break;
            default:
                hm.c3(new hzc(tLObject, (q3d) obj));
                break;
        }
    }
}

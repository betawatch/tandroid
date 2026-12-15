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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uv9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 4;
        byte b3 = 16;
        byte b4 = 19;
        byte b5 = 25;
        byte b6 = 2;
        byte b7 = 1;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new eq9((vv9) obj, tLObject, tL_error, b2));
                break;
            case 1:
                bz9 bz9Var = (bz9) obj;
                int i2 = bz9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    lj7.s1(i2).k4(groupcall.users, false);
                    lj7.s1(i2).d4(groupcall.chats, false);
                    if (bz9Var.P != null && !bz9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (si3.n(groupcall.participants.get(i).peer) == bz9Var.b) {
                                    bz9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = bz9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = bz9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = bz9.J(tL_groupCallParticipantVideo);
                            bz9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, bz9Var.Q, si3.n(bz9Var.y.peer));
                            bm.f3(new ty9(bz9Var, bz9Var.y.video.endpoint, b7));
                            break;
                        } else {
                            bm.f3(new wy9(bz9Var, b6));
                            break;
                        }
                    }
                }
                break;
            case 2:
                bm.f3(new ty9(obj, (Object) tLObject, (byte) 15));
                break;
            case 3:
                bm.f3(new eq9((dra) obj, tL_error, tLObject, b5));
                break;
            case 4:
                bm.f3(new ara((Object) tLObject, obj, (byte) 21));
                break;
            case 5:
                bm.f3(new ara(obj, (Object) tLObject, (byte) 23));
                break;
            case 6:
                aab aabVar = (aab) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    zl7.a0(aabVar.i1).n1(new ArrayList(Arrays.asList(aabVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                bm.f3(new vdb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                bm.f3(new jza((peb) obj, tL_error, tLObject, b3));
                break;
            case 9:
                bm.f3(new seb(obj, (Object) tL_error, b7));
                break;
            case 10:
                bm.f3(new x8b(obj, (byte) 9));
                break;
            case 11:
                bm.f3(new seb(obj, tLObject, b6));
                break;
            case 12:
                bm.f3(new seb(obj, tLObject, b2));
                break;
            case 13:
                bm.f3(new seb(obj, tLObject, b4));
                break;
            case 14:
                bm.f3(new seb(obj, tLObject, (byte) 20));
                break;
            case 15:
                j7c j7cVar = (j7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (j7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? hi6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? hi6.G(currentTime / 30, "Months", new Object[0]) : hi6.G(currentTime / 365, "Years", new Object[0]);
                        if (bf2.n0(chat)) {
                            arrayList.add(hi6.a0("InactiveChatSignature", null, 2131748932, hi6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(hi6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(hi6.a0("InactiveChatSignature", null, 2131748932, hi6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new fub(j7cVar, arrayList, tL_messages_inactiveChats, (byte) 7));
                    break;
                }
                break;
            case 16:
                z8c z8cVar = (z8c) obj;
                if (tLObject != null) {
                    z8cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    z8cVar.getClass();
                    break;
                }
            case 17:
                rbc rbcVar = (rbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    lj7.s1(rbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new gsb(rbcVar, updates, b3), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                bm.f3(new gsb((xdc) obj, tLObject, b4));
                break;
            case 19:
                jgc jgcVar = (jgc) obj;
                jgcVar.getClass();
                bm.f3(new fub(jgcVar, tL_error, tLObject, (byte) 11));
                break;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new gsb(obj, (Object) tLObject, (byte) 27));
                break;
            case 21:
                dlc dlcVar = (dlc) obj;
                dlcVar.getClass();
                bm.f3(new gsb((Object) dlcVar, (Object) tLObject, (byte) 29));
                break;
            case 22:
                ilc ilcVar = (ilc) obj;
                ilcVar.getClass();
                bm.f3(new hlc(ilcVar, tLObject, objArr == true ? 1 : 0));
                break;
            case 23:
                bm.f3(new hlc((ylc) obj, tLObject, b7));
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
                bm.f3(new z2d(wallpapersListActivity, (byte) 6));
                break;
            case 27:
                c7d c7dVar = (c7d) obj;
                if (tLObject != null) {
                    bm.f3(new xxc(c7dVar, tLObject, b5));
                    break;
                }
                break;
            case 28:
                bm.f3(new r8d((s8d) obj, tLObject, objArr2 == true ? 1 : 0));
                break;
            default:
                bm.f3(new r8d(tLObject, (mbd) obj));
                break;
        }
    }
}

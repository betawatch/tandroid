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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rv9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 16;
        byte b4 = 19;
        byte b5 = 25;
        byte b6 = 2;
        byte b7 = 1;
        byte b8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                bm.f3(new aq9(obj, (Object) tLObject, (Object) tL_error, (byte) 4));
                break;
            case 1:
                yy9 yy9Var = (yy9) obj;
                int i = yy9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ij7.s1(i).k4(groupcall.users, false);
                    ij7.s1(i).d4(groupcall.chats, false);
                    if (yy9Var.P != null && !yy9Var.w) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (ri3.n(groupcall.participants.get(i2).peer) == yy9Var.b) {
                                    yy9Var.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = yy9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = yy9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = yy9.J(tL_groupCallParticipantVideo);
                            yy9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, yy9Var.Q, ri3.n(yy9Var.y.peer));
                            bm.f3(new ty9(yy9Var, yy9Var.y.video.endpoint, b8));
                            break;
                        } else {
                            bm.f3(new sy9(yy9Var, b6));
                            break;
                        }
                    }
                }
                break;
            case 2:
                bm.f3(new ty9(obj, (Object) tLObject, (byte) 14));
                break;
            case 3:
                bm.f3(new aq9((zqa) obj, tL_error, tLObject, b5));
                break;
            case 4:
                bm.f3(new hra(tLObject, (kq9) obj, b2));
                break;
            case 5:
                bm.f3(new hra(obj, (Object) tLObject, (byte) 22));
                break;
            case 6:
                x9b x9bVar = (x9b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    wl7.a0(x9bVar.i1).m1(new ArrayList(Arrays.asList(x9bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                bm.f3(new sdb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                bm.f3(new gza((meb) obj, tL_error, tLObject, b3));
                break;
            case 9:
                bm.f3(new efb((ex1) obj, tL_error, b8));
                break;
            case 10:
                bm.f3(new u8b(obj, (byte) 9));
                break;
            case 11:
                bm.f3(new efb((mfb) obj, tLObject, b7));
                break;
            case 12:
                bm.f3(new efb((nfb) obj, tLObject, (byte) 3));
                break;
            case 13:
                bm.f3(new efb((whb) obj, tLObject, b4));
                break;
            case 14:
                bm.f3(new efb((lib) obj, tLObject, b2));
                break;
            case 15:
                c7c c7cVar = (c7c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (c7cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? fi6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? fi6.G(currentTime / 30, "Months", new Object[0]) : fi6.G(currentTime / 365, "Years", new Object[0]);
                        if (bf2.n0(chat)) {
                            arrayList.add(fi6.a0("InactiveChatSignature", null, 2131748932, fi6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (bf2.T(chat)) {
                            arrayList.add(fi6.a0("InactiveChannelSignature", null, 2131748933, G));
                        } else {
                            arrayList.add(fi6.a0("InactiveChatSignature", null, 2131748932, fi6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    bm.f3(new ytb(c7cVar, arrayList, tL_messages_inactiveChats, (byte) 7));
                    break;
                }
                break;
            case 16:
                s8c s8cVar = (s8c) obj;
                if (tLObject != null) {
                    s8cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    s8cVar.getClass();
                    break;
                }
            case 17:
                kbc kbcVar = (kbc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ij7.s1(kbcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        bm.g3(new zrb(kbcVar, updates, b3), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                bm.f3(new zrb((qdc) obj, tLObject, b4));
                break;
            case 19:
                cgc cgcVar = (cgc) obj;
                cgcVar.getClass();
                bm.f3(new ytb(cgcVar, tL_error, tLObject, (byte) 11));
                break;
            case 20:
                int i4 = UndoView.j0;
                bm.f3(new zrb(obj, (Object) tLObject, (byte) 27));
                break;
            case 21:
                wkc wkcVar = (wkc) obj;
                wkcVar.getClass();
                bm.f3(new zrb((Object) wkcVar, (Object) tLObject, (byte) 29));
                break;
            case 22:
                blc blcVar = (blc) obj;
                blcVar.getClass();
                bm.f3(new alc(blcVar, tLObject, b8));
                break;
            case 23:
                bm.f3(new alc((rlc) obj, tLObject, b7));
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
                bm.f3(new q2d(wallpapersListActivity, (byte) 6));
                break;
            case 27:
                s6d s6dVar = (s6d) obj;
                if (tLObject != null) {
                    bm.f3(new qxc(s6dVar, tLObject, b5));
                    break;
                }
                break;
            case 28:
                bm.f3(new i8d((j8d) obj, tLObject, b8));
                break;
            default:
                bm.f3(new i8d(tLObject, (dbd) obj));
                break;
        }
    }
}

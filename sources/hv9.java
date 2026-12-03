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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class hv9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hv9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 26;
        byte b3 = 12;
        byte b4 = 29;
        byte b5 = 28;
        byte b6 = 6;
        byte b7 = 10;
        byte b8 = 9;
        byte b9 = 2;
        byte b10 = 1;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                mv9 mv9Var = (mv9) obj;
                int i2 = mv9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    yg7.s1(i2).i4(groupcall.users, false);
                    yg7.s1(i2).b4(groupcall.chats, false);
                    if (mv9Var.P != null && !mv9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (uh3.n(groupcall.participants.get(i).peer) == mv9Var.b) {
                                    mv9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = mv9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = mv9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = mv9.J(tL_groupCallParticipantVideo);
                            mv9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, mv9Var.Q, uh3.n(mv9Var.y.peer));
                            ol.d3(new zo9(mv9Var, mv9Var.y.video.endpoint, b3));
                            break;
                        } else {
                            ol.d3(new gv9(mv9Var, b9));
                            break;
                        }
                    }
                }
                break;
            case 1:
                ol.d3(new zo9((b7a) obj, tLObject, b2));
                break;
            case 2:
                ol.d3(new hs9(obj, tL_error, tLObject, (byte) 21));
                break;
            case 3:
                ol.d3(new jca(tLObject, (an9) obj, b4));
                break;
            case 4:
                ol.d3(new o2b((s2b) obj, tLObject, b10));
                break;
            case 5:
                v5b v5bVar = (v5b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    oj7.a0(v5bVar.i1).k1(new ArrayList(Arrays.asList(v5bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 6:
                ol.d3(new r9b((StickersActivity) obj, (byte) 1));
                break;
            case 7:
                ol.d3(new iya(obj, (Object) tL_error, (Object) tLObject, (byte) 11));
                break;
            case 8:
                ol.d3(new o2b((yw1) obj, tL_error, b8));
                break;
            case 9:
                ol.d3(new eoa((cfb) obj, b2));
                break;
            case 10:
                ol.d3(new o2b((kbb) obj, tLObject, b7));
                break;
            case 11:
                ol.d3(new o2b((lbb) obj, tLObject, b3));
                break;
            case 12:
                ol.d3(new o2b((vdb) obj, tLObject, b5));
                break;
            case 13:
                ol.d3(new o2b((leb) obj, tLObject, b4));
                break;
            case 14:
                z2c z2cVar = (z2c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (z2cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? of6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? of6.G(currentTime / 30, "Months", new Object[0]) : of6.G(currentTime / 365, "Years", new Object[0]);
                        if (ne2.n0(chat)) {
                            arrayList.add(of6.a0("InactiveChatSignature", null, 2131748957, of6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ne2.T(chat)) {
                            arrayList.add(of6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(of6.a0("InactiveChatSignature", null, 2131748957, of6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    ol.d3(new tyb(z2cVar, arrayList, tL_messages_inactiveChats, b9));
                    break;
                }
                break;
            case 15:
                p4c p4cVar = (p4c) obj;
                if (tLObject != null) {
                    p4cVar.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    p4cVar.getClass();
                    break;
                }
            case 16:
                i7c i7cVar = (i7c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    yg7.s1(i7cVar.e).X3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        ol.e3(new heb((Object) i7cVar, (Object) updates, (byte) 25), 1000L);
                        break;
                    }
                }
                break;
            case 17:
                ol.d3(new heb((o9c) obj, tLObject, b5));
                break;
            case 18:
                zbc zbcVar = (zbc) obj;
                zbcVar.getClass();
                ol.d3(new tyb(b6, zbcVar, tL_error, tLObject));
                break;
            case 19:
                int i4 = UndoView.j0;
                ol.d3(new bac((UndoView) obj, tLObject, b6));
                break;
            case 20:
                xgc xgcVar = (xgc) obj;
                xgcVar.getClass();
                ol.d3(new bac(xgcVar, tLObject, (byte) 8));
                break;
            case 21:
                bhc bhcVar = (bhc) obj;
                bhcVar.getClass();
                ol.d3(new bac(bhcVar, tLObject, b8));
                break;
            case 22:
                ol.d3(new bac((shc) obj, tLObject, b7));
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
                ol.d3(new hqc(wallpapersListActivity, (byte) 23));
                break;
            case 26:
                r2d r2dVar = (r2d) obj;
                if (tLObject != null) {
                    ol.d3(new pzc(r2dVar, tLObject, (byte) 4));
                    break;
                }
                break;
            case 27:
                ol.d3(new pzc((g4d) obj, tLObject, b8));
                break;
            default:
                ol.d3(new pzc(tLObject, (a7d) obj, (byte) 20));
                break;
        }
    }
}

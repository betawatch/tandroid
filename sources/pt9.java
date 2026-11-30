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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pt9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ pt9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 28;
        byte b3 = 24;
        byte b4 = 27;
        byte b5 = 9;
        byte b6 = 21;
        byte b7 = 11;
        byte b8 = 8;
        byte b9 = 2;
        int i = 0;
        Object[] objArr = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ut9 ut9Var = (ut9) obj;
                int i2 = ut9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ef7.s1(i2).j4(groupcall.users, false);
                    ef7.s1(i2).c4(groupcall.chats, false);
                    if (ut9Var.P != null && !ut9Var.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (ig3.n(groupcall.participants.get(i).peer) == ut9Var.b) {
                                    ut9Var.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = ut9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = ut9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = ut9.J(tL_groupCallParticipantVideo);
                            ut9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, ut9Var.Q, ig3.n(ut9Var.y.peer));
                            hl.d3(new fp9(ut9Var, ut9Var.y.video.endpoint, b7));
                            break;
                        } else {
                            hl.d3(new ot9(ut9Var, b9));
                            break;
                        }
                    }
                }
                break;
            case 1:
                hl.d3(new fp9((j5a) obj, tLObject, (byte) 25));
                break;
            case 2:
                hl.d3(new oq9(obj, tL_error, tLObject, b6));
                break;
            case 3:
                hl.d3(new yaa(tLObject, (hl9) obj, b2));
                break;
            case 4:
                hl.d3(new u0b((v0b) obj, tLObject, objArr == true ? 1 : 0));
                break;
            case 5:
                y3b y3bVar = (y3b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    uh7.a0(y3bVar.m1).k1(new ArrayList(Arrays.asList(y3bVar.F1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 6:
                hl.d3(new t7b((StickersActivity) obj, (byte) 1));
                break;
            case 7:
                hl.d3(new lwa((p8b) obj, tL_error, tLObject, b7));
                break;
            case 8:
                hl.d3(new u0b((zv1) obj, tL_error, b8));
                break;
            case 9:
                hl.d3(new lqa((gdb) obj, b3));
                break;
            case 10:
                hl.d3(new u0b((n9b) obj, tLObject, b5));
                break;
            case 11:
                hl.d3(new u0b((o9b) obj, tLObject, b7));
                break;
            case 12:
                hl.d3(new u0b((zbb) obj, tLObject, b4));
                break;
            case 13:
                hl.d3(new u0b((ocb) obj, tLObject, b2));
                break;
            case 14:
                y0c y0cVar = (y0c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (y0cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? xd6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? xd6.G(currentTime / 30, "Months", new Object[0]) : xd6.G(currentTime / 365, "Years", new Object[0]);
                        if (gd2.n0(chat)) {
                            arrayList.add(xd6.a0("InactiveChatSignature", null, 2131748957, xd6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (gd2.T(chat)) {
                            arrayList.add(xd6.a0("InactiveChannelSignature", null, 2131748958, G));
                        } else {
                            arrayList.add(xd6.a0("InactiveChatSignature", null, 2131748957, xd6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    hl.d3(new twb(y0cVar, arrayList, tL_messages_inactiveChats, b9));
                    break;
                }
                break;
            case 15:
                p2c p2cVar = (p2c) obj;
                if (tLObject != null) {
                    p2cVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    p2cVar.getClass();
                    break;
                }
            case 16:
                j5c j5cVar = (j5c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7.s1(j5cVar.e).Y3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        hl.e3(new pcb(j5cVar, updates, b3), 1000L);
                        break;
                    }
                }
                break;
            case 17:
                hl.d3(new pcb((p7c) obj, tLObject, b4));
                break;
            case 18:
                z9c z9cVar = (z9c) obj;
                z9cVar.getClass();
                hl.d3(new twb((byte) 6, (Object) z9cVar, (Object) tL_error, tLObject));
                break;
            case 19:
                int i4 = UndoView.j0;
                hl.d3(new sac((UndoView) obj, tLObject, (byte) 5));
                break;
            case 20:
                wec wecVar = (wec) obj;
                wecVar.getClass();
                hl.d3(new sac(wecVar, tLObject, (byte) 7));
                break;
            case 21:
                afc afcVar = (afc) obj;
                afcVar.getClass();
                hl.d3(new sac(afcVar, tLObject, b8));
                break;
            case 22:
                hl.d3(new sac((qfc) obj, tLObject, b5));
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
                hl.d3(new zoc(wallpapersListActivity, b6));
                break;
            case 26:
                p0d p0dVar = (p0d) obj;
                if (tLObject != null) {
                    hl.d3(new uyc(p0dVar, tLObject, (byte) 3));
                    break;
                }
                break;
            case 27:
                hl.d3(new uyc((e2d) obj, tLObject, b8));
                break;
            default:
                hl.d3(new uyc(tLObject, (y4d) obj, (byte) 19));
                break;
        }
    }
}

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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class u2a implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u2a(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 28;
        byte b3 = 15;
        byte b4 = 14;
        byte b5 = 18;
        byte b6 = 6;
        byte b7 = 19;
        byte b8 = 16;
        byte b9 = 17;
        byte b10 = 2;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm.f3(new es9((v2a) obj, tLObject, tL_error, (byte) 7));
                break;
            case 1:
                q6a q6aVar = (q6a) obj;
                int i2 = q6aVar.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    ep7.s1(i2).k4(groupcall.users, false);
                    ep7.s1(i2).d4(groupcall.chats, false);
                    if (q6aVar.S != null && !q6aVar.w) {
                        while (true) {
                            if (i < groupcall.participants.size()) {
                                if (gl3.n(groupcall.participants.get(i).peer) == q6aVar.b) {
                                    q6aVar.y = groupcall.participants.get(i);
                                } else {
                                    i++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = q6aVar.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = q6aVar.S;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = q6a.J(tL_groupCallParticipantVideo);
                            q6aVar.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, q6aVar.T, gl3.n(q6aVar.y.peer));
                            cm.f3(new ay9(q6aVar, q6aVar.y.video.endpoint, b4));
                            break;
                        } else {
                            cm.f3(new l6a(q6aVar, b10));
                            break;
                        }
                    }
                }
                break;
            case 2:
                cm.f3(new ay9((mia) obj, tLObject, b2));
                break;
            case 3:
                cm.f3(new es9((zya) obj, tL_error, tLObject, b2));
                break;
            case 4:
                cm.f3(new gab(tLObject, (nx9) obj, b6));
                break;
            case 5:
                cm.f3(new gab(obj, (Object) tLObject, (byte) 8));
                break;
            case 6:
                whb whbVar = (whb) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    sr7.a0(whbVar.l1).n1(new ArrayList(Arrays.asList(whbVar.E1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                cm.f3(new qlb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                cm.f3(new eza((lmb) obj, tL_error, tLObject, b7));
                break;
            case 9:
                cm.f3(new gab((ay1) obj, tL_error, b8));
                break;
            case 10:
                cm.f3(new ibb((frb) obj, b3));
                break;
            case 11:
                cm.f3(new gab((jnb) obj, tLObject, b9));
                break;
            case 12:
                cm.f3(new gab((knb) obj, tLObject, b7));
                break;
            case 13:
                cm.f3(new hob((aqb) obj, tLObject, (byte) 5));
                break;
            case 14:
                cm.f3(new hob((oqb) obj, tLObject, b6));
                break;
            case 15:
                ufc ufcVar = (ufc) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (ufcVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? on6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? on6.G(currentTime / 30, "Months", new Object[0]) : on6.G(currentTime / 365, "Years", new Object[0]);
                        if (dg2.n0(chat)) {
                            arrayList.add(on6.a0("InactiveChatSignature", null, 2131748896, on6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (dg2.T(chat)) {
                            arrayList.add(on6.a0("InactiveChannelSignature", null, 2131748897, G));
                        } else {
                            arrayList.add(on6.a0("InactiveChatSignature", null, 2131748896, on6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    cm.f3(new hsb(ufcVar, arrayList, tL_messages_inactiveChats, (byte) 10));
                    break;
                }
                break;
            case 16:
                khc khcVar = (khc) obj;
                if (tLObject != null) {
                    khcVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    khcVar.getClass();
                    break;
                }
            case 17:
                ekc ekcVar = (ekc) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7.s1(ekcVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        cm.g3(new nic(ekcVar, updates, b10), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                cm.f3(new nic((rmc) obj, tLObject, b6));
                break;
            case 19:
                dpc dpcVar = (dpc) obj;
                dpcVar.getClass();
                cm.f3(new hsb(dpcVar, tL_error, tLObject, b3));
                break;
            case 20:
                int i4 = UndoView.m0;
                cm.f3(new nic((UndoView) obj, tLObject, b4));
                break;
            case 21:
                cm.f3(new nic((vsc) obj, tLObject, b8));
                break;
            case 22:
                ztc ztcVar = (ztc) obj;
                ztcVar.getClass();
                cm.f3(new nic(ztcVar, tLObject, b9));
                break;
            case 23:
                duc ducVar = (duc) obj;
                ducVar.getClass();
                cm.f3(new nic(ducVar, tLObject, b5));
                break;
            case 24:
                cm.f3(new nic((tuc) obj, tLObject, b7));
                break;
            case 25:
                cm.f3(new hsb(tLObject, (yuc) obj, tL_error, b8));
                break;
            case 26:
                ((VideoAds) obj).lambda$load$1(tLObject, tL_error);
                break;
            case 27:
                VoIPService.lambda$updateServerConfig$104((SharedPreferences) obj, tLObject, tL_error);
                break;
            case 28:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj;
                wallpapersListActivity.getClass();
                cm.f3(new m6d(wallpapersListActivity, (byte) 18));
                break;
            default:
                ohd ohdVar = (ohd) obj;
                if (tLObject != null) {
                    cm.f3(new mad(ohdVar, tLObject, b9));
                    break;
                }
                break;
        }
    }
}

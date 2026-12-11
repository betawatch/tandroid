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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class lu9 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo;
        byte b = this.a;
        byte b2 = 14;
        byte b3 = 20;
        byte b4 = 19;
        byte b5 = 3;
        byte b6 = 2;
        byte b7 = 1;
        byte b8 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                am.f3(new ep9((mu9) obj, tLObject, tL_error, b6));
                break;
            case 1:
                tx9 tx9Var = (tx9) obj;
                int i = tx9Var.e;
                if (tLObject instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                    li7.s1(i).k4(groupcall.users, false);
                    li7.s1(i).d4(groupcall.chats, false);
                    if (tx9Var.P != null && !tx9Var.w) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < groupcall.participants.size()) {
                                if (fi3.n(groupcall.participants.get(i2).peer) == tx9Var.b) {
                                    tx9Var.y = groupcall.participants.get(i2);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        TLRPC.GroupCallParticipant groupCallParticipant = tx9Var.y;
                        if (groupCallParticipant != null && (tL_groupCallParticipantVideo = groupCallParticipant.video) != null) {
                            NativeInstance nativeInstance = tx9Var.P;
                            String str = tL_groupCallParticipantVideo.endpoint;
                            NativeInstance.SsrcGroup[] J = tx9.J(tL_groupCallParticipantVideo);
                            tx9Var.K(J);
                            nativeInstance.addIncomingVideoOutput(2, str, J, tx9Var.Q, fi3.n(tx9Var.y.peer));
                            am.f3(new nx9(tx9Var, tx9Var.y.video.endpoint, b8));
                            break;
                        } else {
                            am.f3(new mx9(tx9Var, b6));
                            break;
                        }
                    }
                }
                break;
            case 2:
                am.f3(new nx9((i9a) obj, tLObject, b2));
                break;
            case 3:
                am.f3(new ep9(obj, (Object) tL_error, (Object) tLObject, (byte) 23));
                break;
            case 4:
                am.f3(new zpa(tLObject, (ox9) obj, b3));
                break;
            case 5:
                am.f3(new zpa(obj, (Object) tLObject, (byte) 22));
                break;
            case 6:
                k8b k8bVar = (k8b) obj;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    zk7.a0(k8bVar.i1).l1(new ArrayList(Arrays.asList(k8bVar.B1.k)), true, true, true, 0, false, 0, 0L);
                    break;
                }
                break;
            case 7:
                am.f3(new fcb((StickersActivity) obj, (byte) 1));
                break;
            case 8:
                am.f3(new j0b((adb) obj, tL_error, tLObject, b2));
                break;
            case 9:
                am.f3(new sdb((ex1) obj, tL_error, b8));
                break;
            case 10:
                am.f3(new lab(obj, (byte) 6));
                break;
            case 11:
                am.f3(new sdb((aeb) obj, tLObject, b7));
                break;
            case 12:
                am.f3(new sdb((beb) obj, tLObject, b5));
                break;
            case 13:
                am.f3(new sdb((kgb) obj, tLObject, b4));
                break;
            case 14:
                am.f3(new sdb((zgb) obj, tLObject, b3));
                break;
            case 15:
                j5c j5cVar = (j5c) obj;
                if (tL_error == null) {
                    TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) tLObject;
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < tL_messages_inactiveChats.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_inactiveChats.chats.get(i3);
                        int currentTime = (j5cVar.getConnectionsManager().getCurrentTime() - tL_messages_inactiveChats.dates.get(i3).intValue()) / 86400;
                        String G = currentTime < 30 ? jh6.G(currentTime, "Days", new Object[0]) : currentTime < 365 ? jh6.G(currentTime / 30, "Months", new Object[0]) : jh6.G(currentTime / 365, "Years", new Object[0]);
                        if (ve2.n0(chat)) {
                            arrayList.add(jh6.a0("InactiveChatSignature", null, 2131748941, jh6.G(chat.participants_count, "Members", new Object[0]), G));
                        } else if (ve2.T(chat)) {
                            arrayList.add(jh6.a0("InactiveChannelSignature", null, 2131748942, G));
                        } else {
                            arrayList.add(jh6.a0("InactiveChatSignature", null, 2131748941, jh6.G(chat.participants_count, "Members", new Object[0]), G));
                        }
                    }
                    am.f3(new ezb(j5cVar, arrayList, tL_messages_inactiveChats, (byte) 5));
                    break;
                }
                break;
            case 16:
                z6c z6cVar = (z6c) obj;
                if (tLObject != null) {
                    z6cVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    break;
                } else {
                    z6cVar.getClass();
                    break;
                }
            case 17:
                r9c r9cVar = (r9c) obj;
                if (tLObject != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    li7.s1(r9cVar.e).Z3(updates, false);
                    if (!updates.chats.isEmpty()) {
                        am.g3(new nqb((Object) r9cVar, (Object) updates, (byte) 16), 1000L);
                        break;
                    }
                }
                break;
            case 18:
                am.f3(new nqb((xbc) obj, tLObject, b4));
                break;
            case 19:
                jec jecVar = (jec) obj;
                jecVar.getClass();
                am.f3(new ezb(jecVar, tL_error, tLObject, (byte) 9));
                break;
            case 20:
                int i4 = UndoView.j0;
                am.f3(new nqb(obj, (Object) tLObject, (byte) 27));
                break;
            case 21:
                djc djcVar = (djc) obj;
                djcVar.getClass();
                am.f3(new nqb((Object) djcVar, (Object) tLObject, (byte) 29));
                break;
            case 22:
                ijc ijcVar = (ijc) obj;
                ijcVar.getClass();
                am.f3(new hjc(ijcVar, tLObject, b8));
                break;
            case 23:
                am.f3(new hjc((yjc) obj, tLObject, b7));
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
                am.f3(new j2d(wallpapersListActivity, b5));
                break;
            case 27:
                z4d z4dVar = (z4d) obj;
                if (tLObject != null) {
                    am.f3(new xvc(z4dVar, tLObject, (byte) 25));
                    break;
                }
                break;
            case 28:
                am.f3(new m6d((n6d) obj, tLObject, b8));
                break;
            default:
                am.f3(new m6d(tLObject, (i9d) obj));
                break;
        }
    }
}

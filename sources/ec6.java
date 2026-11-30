// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ec6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fc6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ec6(fc6 fc6Var, int i, byte b) {
        this.a = b;
        this.b = fc6Var;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[LOOP:3: B:35:0x00cb->B:36:0x00cd, LOOP_END] */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int size;
        int i;
        TLRPC.GroupCall groupCall;
        switch (this.a) {
            case 0:
                fc6 fc6Var = this.b;
                int i2 = this.c;
                fc6Var.getClass();
                hl.d3(new d66((Object) fc6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                fc6 fc6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                fc6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            fc6Var2.w(tL_error);
                            break;
                        } else {
                            hl.d3(new dc6(fc6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7.s1(fc6Var2.e).j4(updates.users, false);
                    ef7.s1(fc6Var2.e).c4(updates.chats, false);
                    ArrayList y0 = ef7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        fc6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    hl.d3(new f66(fc6Var2, ef7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 9));
                    ef7.s1(fc6Var2.e).Y3(updates, false);
                    boolean z = fc6Var2.q() || ((groupCall = fc6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = ef7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == fc6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (ig3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == fc6Var2.b) {
                                        fc6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (fc6Var2.y != null) {
                                ArrayList y03 = ef7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                tn8.q(fc6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                fc6Var2.x = true;
                                if (!fc6Var2.w || !fc6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = fc6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(fc6Var2.e).sendRequest(leavegroupcall, new cc6(fc6Var2, b));
                                    break;
                                } else {
                                    fc6Var2.y(tL_dataJSON, z);
                                    hl.d3(new dc6(fc6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = ef7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    tn8.q(fc6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    fc6Var2.x = true;
                    if (!fc6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = fc6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(fc6Var2.e).sendRequest(leavegroupcall2, new cc6(fc6Var2, b));
                }
                break;
        }
    }
}

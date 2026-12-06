// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class me6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ me6(ne6 ne6Var, int i, byte b) {
        this.a = b;
        this.b = ne6Var;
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
                ne6 ne6Var = this.b;
                int i2 = this.c;
                ne6Var.getClass();
                ul.e3(new l86((Object) ne6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                ne6 ne6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                ne6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ne6Var2.w(tL_error);
                            break;
                        } else {
                            ul.e3(new le6(ne6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7.s1(ne6Var2.e).k4(updates.users, false);
                    qh7.s1(ne6Var2.e).d4(updates.chats, false);
                    ArrayList y0 = qh7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        ne6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    ul.e3(new j86(ne6Var2, qh7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 10));
                    qh7.s1(ne6Var2.e).Z3(updates, false);
                    boolean z = ne6Var2.q() || ((groupCall = ne6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = qh7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == ne6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (ai3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == ne6Var2.b) {
                                        ne6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (ne6Var2.y != null) {
                                ArrayList y03 = qh7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                er8.q(ne6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                ne6Var2.x = true;
                                if (!ne6Var2.w || !ne6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = ne6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(ne6Var2.e).sendRequest(leavegroupcall, new ke6(ne6Var2, b));
                                    break;
                                } else {
                                    ne6Var2.y(tL_dataJSON, z);
                                    ul.e3(new le6(ne6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = qh7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    er8.q(ne6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    ne6Var2.x = true;
                    if (!ne6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = ne6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(ne6Var2.e).sendRequest(leavegroupcall2, new ke6(ne6Var2, b));
                }
                break;
        }
    }
}

// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_leaveGroupCall;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dh6(eh6 eh6Var, int i, byte b) {
        this.a = b;
        this.b = eh6Var;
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
                eh6 eh6Var = this.b;
                int i2 = this.c;
                eh6Var.getClass();
                bm.g3(new cb6((Object) eh6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                eh6 eh6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                eh6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            eh6Var2.w(tL_error);
                            break;
                        } else {
                            bm.g3(new ch6(eh6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(eh6Var2.e).m4(updates.users, false);
                    pk7.u1(eh6Var2.e).f4(updates.chats, false);
                    ArrayList y0 = pk7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        eh6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    bm.g3(new n86(eh6Var2, pk7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 14));
                    pk7.u1(eh6Var2.e).b4(updates, false);
                    boolean z = eh6Var2.q() || ((groupCall = eh6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = pk7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == eh6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (qi3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == eh6Var2.b) {
                                        eh6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (eh6Var2.y != null) {
                                ArrayList y03 = pk7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                vu8.r(eh6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                eh6Var2.x = true;
                                if (!eh6Var2.w || !eh6Var2.c()) {
                                    TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall = new TLMethod_phone_leaveGroupCall();
                                    tLMethod_phone_leaveGroupCall.call = eh6Var2.f;
                                    tLMethod_phone_leaveGroupCall.source = i3;
                                    ConnectionsManager.getInstance(eh6Var2.e).sendRequest(tLMethod_phone_leaveGroupCall, new bh6(eh6Var2, b));
                                    break;
                                } else {
                                    eh6Var2.y(tL_dataJSON, z);
                                    bm.g3(new ch6(eh6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = pk7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    vu8.r(eh6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    eh6Var2.x = true;
                    if (!eh6Var2.w) {
                    }
                    TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall2 = new TLMethod_phone_leaveGroupCall();
                    tLMethod_phone_leaveGroupCall2.call = eh6Var2.f;
                    tLMethod_phone_leaveGroupCall2.source = i3;
                    ConnectionsManager.getInstance(eh6Var2.e).sendRequest(tLMethod_phone_leaveGroupCall2, new bh6(eh6Var2, b));
                }
                break;
        }
    }
}

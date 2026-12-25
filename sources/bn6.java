// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_leaveGroupCall;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bn6(cn6 cn6Var, int i, byte b) {
        this.a = b;
        this.b = cn6Var;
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
                cn6 cn6Var = this.b;
                int i2 = this.c;
                cn6Var.getClass();
                cn.g3(new bh6((Object) cn6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                cn6 cn6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                cn6Var2.I = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            cn6Var2.w(tL_error);
                            break;
                        } else {
                            cn.g3(new an6(cn6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(cn6Var2.e).p4(updates.users, false);
                    cq7.w1(cn6Var2.e).i4(updates.chats, false);
                    ArrayList z0 = cq7.z0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = z0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = z0.get(i4);
                        i4++;
                        cn6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    cn.g3(new mc6(cn6Var2, cq7.A0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 22));
                    cq7.w1(cn6Var2.e).e4(updates, false);
                    boolean z = cn6Var2.q() || ((groupCall = cn6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList z02 = cq7.z0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = z02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = z02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == cn6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (im3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == cn6Var2.b) {
                                        cn6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (cn6Var2.y != null) {
                                ArrayList z03 = cq7.z0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = z03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = z03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                k09.r(cn6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                cn6Var2.x = true;
                                if (!cn6Var2.w || !cn6Var2.c()) {
                                    TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall = new TLMethod_phone_leaveGroupCall();
                                    tLMethod_phone_leaveGroupCall.call = cn6Var2.f;
                                    tLMethod_phone_leaveGroupCall.source = i3;
                                    ConnectionsManager.getInstance(cn6Var2.e).sendRequest(tLMethod_phone_leaveGroupCall, new zm6(cn6Var2, b));
                                    break;
                                } else {
                                    cn6Var2.y(tL_dataJSON, z);
                                    cn.g3(new an6(cn6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList z032 = cq7.z0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = z032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    k09.r(cn6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    cn6Var2.x = true;
                    if (!cn6Var2.w) {
                    }
                    TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall2 = new TLMethod_phone_leaveGroupCall();
                    tLMethod_phone_leaveGroupCall2.call = cn6Var2.f;
                    tLMethod_phone_leaveGroupCall2.source = i3;
                    ConnectionsManager.getInstance(cn6Var2.e).sendRequest(tLMethod_phone_leaveGroupCall2, new zm6(cn6Var2, b));
                }
                break;
        }
    }
}

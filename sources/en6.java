// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_phone_leaveGroupCall;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ en6(fn6 fn6Var, int i, byte b) {
        this.a = b;
        this.b = fn6Var;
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
                fn6 fn6Var = this.b;
                int i2 = this.c;
                fn6Var.getClass();
                cn.g3(new dh6((Object) fn6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                fn6 fn6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                fn6Var2.I = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            fn6Var2.w(tL_error);
                            break;
                        } else {
                            cn.g3(new dn6(fn6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(fn6Var2.e).o4(updates.users, false);
                    pq7.v1(fn6Var2.e).h4(updates.chats, false);
                    ArrayList y0 = pq7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        fn6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    cn.g3(new pc6(fn6Var2, pq7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 22));
                    pq7.v1(fn6Var2.e).d4(updates, false);
                    boolean z = fn6Var2.q() || ((groupCall = fn6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = pq7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == fn6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (km3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == fn6Var2.b) {
                                        fn6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (fn6Var2.y != null) {
                                ArrayList y03 = pq7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                j19.r(fn6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                fn6Var2.x = true;
                                if (!fn6Var2.w || !fn6Var2.c()) {
                                    TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall = new TLMethod_phone_leaveGroupCall();
                                    tLMethod_phone_leaveGroupCall.call = fn6Var2.f;
                                    tLMethod_phone_leaveGroupCall.source = i3;
                                    ConnectionsManager.getInstance(fn6Var2.e).sendRequest(tLMethod_phone_leaveGroupCall, new cn6(fn6Var2, b));
                                    break;
                                } else {
                                    fn6Var2.y(tL_dataJSON, z);
                                    cn.g3(new dn6(fn6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = pq7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    j19.r(fn6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    fn6Var2.x = true;
                    if (!fn6Var2.w) {
                    }
                    TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall2 = new TLMethod_phone_leaveGroupCall();
                    tLMethod_phone_leaveGroupCall2.call = fn6Var2.f;
                    tLMethod_phone_leaveGroupCall2.source = i3;
                    ConnectionsManager.getInstance(fn6Var2.e).sendRequest(tLMethod_phone_leaveGroupCall2, new cn6(fn6Var2, b));
                }
                break;
        }
    }
}

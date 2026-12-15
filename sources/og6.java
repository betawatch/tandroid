// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ og6(pg6 pg6Var, int i, byte b) {
        this.a = b;
        this.b = pg6Var;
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
                pg6 pg6Var = this.b;
                int i2 = this.c;
                pg6Var.getClass();
                bm.f3(new na6((Object) pg6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                pg6 pg6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                pg6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            pg6Var2.w(tL_error);
                            break;
                        } else {
                            bm.f3(new ng6(pg6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    lj7.s1(pg6Var2.e).k4(updates.users, false);
                    lj7.s1(pg6Var2.e).d4(updates.chats, false);
                    ArrayList y0 = lj7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        pg6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    bm.f3(new z76(pg6Var2, lj7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 13));
                    lj7.s1(pg6Var2.e).Z3(updates, false);
                    boolean z = pg6Var2.q() || ((groupCall = pg6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = lj7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == pg6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (si3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == pg6Var2.b) {
                                        pg6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (pg6Var2.y != null) {
                                ArrayList y03 = lj7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                ct8.r(pg6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                pg6Var2.x = true;
                                if (!pg6Var2.w || !pg6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = pg6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(pg6Var2.e).sendRequest(leavegroupcall, new mg6(pg6Var2, b));
                                    break;
                                } else {
                                    pg6Var2.y(tL_dataJSON, z);
                                    bm.f3(new ng6(pg6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = lj7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    ct8.r(pg6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    pg6Var2.x = true;
                    if (!pg6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = pg6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(pg6Var2.e).sendRequest(leavegroupcall2, new mg6(pg6Var2, b));
                }
                break;
        }
    }
}

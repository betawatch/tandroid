// default package

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ he6(ie6 ie6Var, int i, byte b) {
        this.a = b;
        this.b = ie6Var;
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
                ie6 ie6Var = this.b;
                int i2 = this.c;
                ie6Var.getClass();
                pl.e3(new g86((Object) ie6Var, i2, (Object) tLObject, (Object) tL_error, (byte) 1));
                break;
            default:
                ie6 ie6Var2 = this.b;
                int i3 = this.c;
                byte b = 0;
                ie6Var2.F = false;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        if (!"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            ie6Var2.w(tL_error);
                            break;
                        } else {
                            pl.e3(new ge6(ie6Var2, (byte) 4));
                            break;
                        }
                    }
                } else {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kh7.s1(ie6Var2.e).k4(updates.users, false);
                    kh7.s1(ie6Var2.e).d4(updates.chats, false);
                    ArrayList y0 = kh7.y0(updates, TL_update.TL_updateGroupCall.class);
                    int size2 = y0.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj = y0.get(i4);
                        i4++;
                        ie6Var2.s = ((TL_update.TL_updateGroupCall) obj).call;
                    }
                    pl.e3(new e86(ie6Var2, kh7.z0(updates, TL_update.TL_updateGroupCallMessage.class), (byte) 10));
                    kh7.s1(ie6Var2.e).Z3(updates, false);
                    boolean z = ie6Var2.q() || ((groupCall = ie6Var2.s) != null && groupCall.rtmp_stream);
                    ArrayList y02 = kh7.y0(updates, TL_update.TL_updateGroupCallParticipants.class);
                    int size3 = y02.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        Object obj2 = y02.get(i5);
                        i5++;
                        TL_update.TL_updateGroupCallParticipants tL_updateGroupCallParticipants = (TL_update.TL_updateGroupCallParticipants) obj2;
                        if (tL_updateGroupCallParticipants.call.id == ie6Var2.j() && !z) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < tL_updateGroupCallParticipants.participants.size()) {
                                    if (uh3.n(tL_updateGroupCallParticipants.participants.get(i6).peer) == ie6Var2.b) {
                                        ie6Var2.y = tL_updateGroupCallParticipants.participants.get(i6);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            if (ie6Var2.y != null) {
                                ArrayList y03 = kh7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                                size = y03.size();
                                TLRPC.TL_dataJSON tL_dataJSON = null;
                                i = 0;
                                while (i < size) {
                                    Object obj3 = y03.get(i);
                                    i++;
                                    tL_dataJSON = ((TL_update.TL_updateGroupCallConnection) obj3).params;
                                }
                                xq8.q(ie6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                                ie6Var2.x = true;
                                if (!ie6Var2.w || !ie6Var2.c()) {
                                    TL_phone.leaveGroupCall leavegroupcall = new TL_phone.leaveGroupCall();
                                    leavegroupcall.call = ie6Var2.f;
                                    leavegroupcall.source = i3;
                                    ConnectionsManager.getInstance(ie6Var2.e).sendRequest(leavegroupcall, new fe6(ie6Var2, b));
                                    break;
                                } else {
                                    ie6Var2.y(tL_dataJSON, z);
                                    pl.e3(new ge6(ie6Var2, (byte) 0));
                                    break;
                                }
                            }
                        }
                    }
                    ArrayList y032 = kh7.y0(updates, TL_update.TL_updateGroupCallConnection.class);
                    size = y032.size();
                    TLRPC.TL_dataJSON tL_dataJSON2 = null;
                    i = 0;
                    while (i < size) {
                    }
                    xq8.q(ie6Var2.f.id, new StringBuilder("[LivePlayer] joined call "));
                    ie6Var2.x = true;
                    if (!ie6Var2.w) {
                    }
                    TL_phone.leaveGroupCall leavegroupcall2 = new TL_phone.leaveGroupCall();
                    leavegroupcall2.call = ie6Var2.f;
                    leavegroupcall2.source = i3;
                    ConnectionsManager.getInstance(ie6Var2.e).sendRequest(leavegroupcall2, new fe6(ie6Var2, b));
                }
                break;
        }
    }
}

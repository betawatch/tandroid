// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ke7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ke7(ij7 ij7Var, int i, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        boolean z;
        long j;
        boolean z2;
        long j2;
        long j3;
        int i2 = 0;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                this.b.getConnectionsManager().cancelRequestsForGuid(this.c);
                break;
            case 1:
                ij7 ij7Var = this.b;
                int i3 = this.c;
                if ((ij7Var.Q1 == null && ij7Var.R1 == null && !ij7Var.O1) || ((i = ij7Var.P1) != 0 && i3 < i)) {
                    ro6 ro6Var = null;
                    Utilities.d.b(new pd7(ij7Var, ro6Var, ro6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                ij7 ij7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ro6 ro6Var2 = ij7Var2.D0;
                int m = ro6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) ro6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                xa7 xa7Var = (xa7) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) xa7Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - xa7Var.w0) < i8) {
                                            xa7Var.w0 = j2;
                                            TLRPC.TL_messages_getPollResults tL_messages_getPollResults = new TLRPC.TL_messages_getPollResults();
                                            tL_messages_getPollResults.peer = ij7Var2.j1(xa7.B0(xa7Var.k));
                                            tL_messages_getPollResults.msg_id = xa7Var.f1();
                                            TLRPC.Message message = xa7Var.k;
                                            if (message != null && xa7Var.D == 17) {
                                                TLRPC.MessageMedia o1 = xa7.o1(message);
                                                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) o1).poll.hash;
                                                    tL_messages_getPollResults.poll_hash = j3;
                                                    ij7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new fa1((byte) 6, ij7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tL_messages_getPollResults.poll_hash = j3;
                                            ij7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new fa1((byte) 6, ij7Var2, z4));
                                        } else if (!xa7Var.v0 && !z4) {
                                            sparseArray.remove(xa7Var.f1());
                                            size--;
                                            i7--;
                                        }
                                        i7++;
                                        z3 = z5;
                                        elapsedRealtime = j2;
                                    } else {
                                        i5 = Math.min(i5, i9 - i4);
                                    }
                                }
                                z2 = z3;
                                i8 = 30000;
                                j2 = elapsedRealtime;
                                boolean z52 = z2;
                                if (Math.abs(j2 - xa7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    ij7Var2.F0 = Math.min(ij7Var2.F0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    ro6Var2.l(ro6Var2.j(i6));
                                    m--;
                                    i6--;
                                }
                            }
                        }
                    }
                    i6++;
                    i2 = 0;
                    z3 = z;
                    elapsedRealtime = j;
                }
                ij7Var2.E0 = ro6Var2.m();
                break;
            default:
                ij7 ij7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    ij7Var3.u4(i10);
                    break;
                } else {
                    ij7Var3.j0 = false;
                    ij7Var3.B();
                    break;
                }
        }
    }
}

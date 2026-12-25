// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollResults;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cl7(cq7 cq7Var, int i, byte b) {
        this.a = b;
        this.b = cq7Var;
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
                cq7 cq7Var = this.b;
                int i3 = this.c;
                if ((cq7Var.T1 == null && cq7Var.U1 == null && !cq7Var.R1) || ((i = cq7Var.S1) != 0 && i3 < i)) {
                    jv6 jv6Var = null;
                    Utilities.d.b(new wo7(cq7Var, jv6Var, jv6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                cq7 cq7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                jv6 jv6Var2 = cq7Var2.G0;
                int m = jv6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) jv6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                qh7 qh7Var = (qh7) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) qh7Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - qh7Var.w0) < i8) {
                                            qh7Var.w0 = j2;
                                            TLMethod_messages_getPollResults tLMethod_messages_getPollResults = new TLMethod_messages_getPollResults();
                                            tLMethod_messages_getPollResults.peer = cq7Var2.n1(qh7.E0(qh7Var.k));
                                            tLMethod_messages_getPollResults.msg_id = qh7Var.i1();
                                            TLRPC.Message message = qh7Var.k;
                                            if (message != null && qh7Var.D == 17) {
                                                TLRPC.MessageMedia r1 = qh7.r1(message);
                                                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) r1).poll.hash;
                                                    tLMethod_messages_getPollResults.poll_hash = j3;
                                                    cq7Var2.getConnectionsManager().sendRequest(tLMethod_messages_getPollResults, new tb1((byte) 6, cq7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tLMethod_messages_getPollResults.poll_hash = j3;
                                            cq7Var2.getConnectionsManager().sendRequest(tLMethod_messages_getPollResults, new tb1((byte) 6, cq7Var2, z4));
                                        } else if (!qh7Var.v0 && !z4) {
                                            sparseArray.remove(qh7Var.i1());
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
                                if (Math.abs(j2 - qh7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    cq7Var2.I0 = Math.min(cq7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    jv6Var2.l(jv6Var2.j(i6));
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
                cq7Var2.H0 = jv6Var2.m();
                break;
            default:
                cq7 cq7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    cq7Var3.z4(i10);
                    break;
                } else {
                    cq7Var3.m0 = false;
                    cq7Var3.B();
                    break;
                }
        }
    }
}

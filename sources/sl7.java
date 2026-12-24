// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollResults;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class sl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ sl7(pq7 pq7Var, int i, byte b) {
        this.a = b;
        this.b = pq7Var;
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
                pq7 pq7Var = this.b;
                int i3 = this.c;
                if ((pq7Var.T1 == null && pq7Var.U1 == null && !pq7Var.R1) || ((i = pq7Var.S1) != 0 && i3 < i)) {
                    mv6 mv6Var = null;
                    Utilities.d.b(new jp7(pq7Var, mv6Var, mv6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                pq7 pq7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                mv6 mv6Var2 = pq7Var2.G0;
                int m = mv6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) mv6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                fi7 fi7Var = (fi7) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) fi7Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - fi7Var.w0) < i8) {
                                            fi7Var.w0 = j2;
                                            TLMethod_messages_getPollResults tLMethod_messages_getPollResults = new TLMethod_messages_getPollResults();
                                            tLMethod_messages_getPollResults.peer = pq7Var2.m1(fi7.E0(fi7Var.k));
                                            tLMethod_messages_getPollResults.msg_id = fi7Var.i1();
                                            TLRPC.Message message = fi7Var.k;
                                            if (message != null && fi7Var.D == 17) {
                                                TLRPC.MessageMedia r1 = fi7.r1(message);
                                                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) r1).poll.hash;
                                                    tLMethod_messages_getPollResults.poll_hash = j3;
                                                    pq7Var2.getConnectionsManager().sendRequest(tLMethod_messages_getPollResults, new vb1((byte) 6, pq7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tLMethod_messages_getPollResults.poll_hash = j3;
                                            pq7Var2.getConnectionsManager().sendRequest(tLMethod_messages_getPollResults, new vb1((byte) 6, pq7Var2, z4));
                                        } else if (!fi7Var.v0 && !z4) {
                                            sparseArray.remove(fi7Var.i1());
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
                                if (Math.abs(j2 - fi7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    pq7Var2.I0 = Math.min(pq7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    mv6Var2.l(mv6Var2.j(i6));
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
                pq7Var2.H0 = mv6Var2.m();
                break;
            default:
                pq7 pq7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    pq7Var3.y4(i10);
                    break;
                } else {
                    pq7Var3.m0 = false;
                    pq7Var3.B();
                    break;
                }
        }
    }
}

// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class il7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ il7(kq7 kq7Var, int i, byte b) {
        this.a = b;
        this.b = kq7Var;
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
                kq7 kq7Var = this.b;
                int i3 = this.c;
                if ((kq7Var.T1 == null && kq7Var.U1 == null && !kq7Var.R1) || ((i = kq7Var.S1) != 0 && i3 < i)) {
                    fv6 fv6Var = null;
                    Utilities.d.b(new ep7(kq7Var, fv6Var, fv6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                kq7 kq7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                fv6 fv6Var2 = kq7Var2.G0;
                int m = fv6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) fv6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                vh7 vh7Var = (vh7) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) vh7Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - vh7Var.w0) < i8) {
                                            vh7Var.w0 = j2;
                                            n7d n7dVar = new n7d();
                                            n7dVar.peer = kq7Var2.n1(vh7.E0(vh7Var.k));
                                            n7dVar.msg_id = vh7Var.i1();
                                            TLRPC.Message message = vh7Var.k;
                                            if (message != null && vh7Var.D == 17) {
                                                TLRPC.MessageMedia r1 = vh7.r1(message);
                                                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) r1).poll.hash;
                                                    n7dVar.poll_hash = j3;
                                                    kq7Var2.getConnectionsManager().sendRequest(n7dVar, new pb1((byte) 6, kq7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            n7dVar.poll_hash = j3;
                                            kq7Var2.getConnectionsManager().sendRequest(n7dVar, new pb1((byte) 6, kq7Var2, z4));
                                        } else if (!vh7Var.v0 && !z4) {
                                            sparseArray.remove(vh7Var.i1());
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
                                if (Math.abs(j2 - vh7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    kq7Var2.I0 = Math.min(kq7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    fv6Var2.l(fv6Var2.j(i6));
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
                kq7Var2.H0 = fv6Var2.m();
                break;
            default:
                kq7 kq7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    kq7Var3.A4(i10);
                    break;
                } else {
                    kq7Var3.m0 = false;
                    kq7Var3.B();
                    break;
                }
        }
    }
}

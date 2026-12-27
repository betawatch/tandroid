// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ tk7(wp7 wp7Var, int i, byte b) {
        this.a = b;
        this.b = wp7Var;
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
                wp7 wp7Var = this.b;
                int i3 = this.c;
                if ((wp7Var.T1 == null && wp7Var.U1 == null && !wp7Var.R1) || ((i = wp7Var.S1) != 0 && i3 < i)) {
                    dv6 dv6Var = null;
                    Utilities.d.b(new qo7(wp7Var, dv6Var, dv6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                wp7 wp7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                dv6 dv6Var2 = wp7Var2.G0;
                int m = dv6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) dv6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                hh7 hh7Var = (hh7) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) hh7Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - hh7Var.w0) < i8) {
                                            hh7Var.w0 = j2;
                                            d6d d6dVar = new d6d();
                                            d6dVar.peer = wp7Var2.n1(hh7.E0(hh7Var.k));
                                            d6dVar.msg_id = hh7Var.i1();
                                            TLRPC.Message message = hh7Var.k;
                                            if (message != null && hh7Var.D == 17) {
                                                TLRPC.MessageMedia r1 = hh7.r1(message);
                                                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) r1).poll.hash;
                                                    d6dVar.poll_hash = j3;
                                                    wp7Var2.getConnectionsManager().sendRequest(d6dVar, new ob1((byte) 6, wp7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            d6dVar.poll_hash = j3;
                                            wp7Var2.getConnectionsManager().sendRequest(d6dVar, new ob1((byte) 6, wp7Var2, z4));
                                        } else if (!hh7Var.v0 && !z4) {
                                            sparseArray.remove(hh7Var.i1());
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
                                if (Math.abs(j2 - hh7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    wp7Var2.I0 = Math.min(wp7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    dv6Var2.l(dv6Var2.j(i6));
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
                wp7Var2.H0 = dv6Var2.m();
                break;
            default:
                wp7 wp7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    wp7Var3.A4(i10);
                    break;
                } else {
                    wp7Var3.m0 = false;
                    wp7Var3.B();
                    break;
                }
        }
    }
}

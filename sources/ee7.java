// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ee7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ee7(gj7 gj7Var, int i, byte b) {
        this.a = b;
        this.b = gj7Var;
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
                gj7 gj7Var = this.b;
                int i3 = this.c;
                if ((gj7Var.T1 == null && gj7Var.U1 == null && !gj7Var.R1) || ((i = gj7Var.S1) != 0 && i3 < i)) {
                    xo6 xo6Var = null;
                    Utilities.d.b(new bi7(gj7Var, xo6Var, xo6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                gj7 gj7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                xo6 xo6Var2 = gj7Var2.G0;
                int m = xo6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) xo6Var2.n(i6);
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
                                ojc ojcVar = ((TLRPC.TL_messageMediaPoll) xa7Var.k.media).poll;
                                int i9 = ojcVar.close_date;
                                boolean z4 = (i9 == 0 || ojcVar.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - xa7Var.w0) < i8) {
                                            xa7Var.w0 = j2;
                                            lzd lzdVar = new lzd();
                                            lzdVar.peer = gj7Var2.n1(xa7.E0(xa7Var.k));
                                            lzdVar.msg_id = xa7Var.j1();
                                            TLRPC.Message message = xa7Var.k;
                                            if (message != null && xa7Var.D == 17) {
                                                TLRPC.MessageMedia s1 = xa7.s1(message);
                                                if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) s1).poll.hash;
                                                    lzdVar.poll_hash = j3;
                                                    gj7Var2.getConnectionsManager().sendRequest(lzdVar, new ka1(gj7Var2, z4, (byte) 6));
                                                }
                                            }
                                            j3 = 0;
                                            lzdVar.poll_hash = j3;
                                            gj7Var2.getConnectionsManager().sendRequest(lzdVar, new ka1(gj7Var2, z4, (byte) 6));
                                        } else if (!xa7Var.v0 && !z4) {
                                            sparseArray.remove(xa7Var.j1());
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
                                    gj7Var2.I0 = Math.min(gj7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    xo6Var2.l(xo6Var2.j(i6));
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
                gj7Var2.H0 = xo6Var2.m();
                break;
            default:
                gj7 gj7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    gj7Var3.A4(i10);
                    break;
                } else {
                    gj7Var3.m0 = false;
                    gj7Var3.B();
                    break;
                }
        }
    }
}

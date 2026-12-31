// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gb7(gg7 gg7Var, int i, byte b) {
        this.a = b;
        this.b = gg7Var;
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
                gg7 gg7Var = this.b;
                int i3 = this.c;
                if ((gg7Var.T1 == null && gg7Var.U1 == null && !gg7Var.R1) || ((i = gg7Var.S1) != 0 && i3 < i)) {
                    bm6 bm6Var = null;
                    Utilities.d.b(new la7(gg7Var, bm6Var, bm6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                gg7 gg7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                bm6 bm6Var2 = gg7Var2.G0;
                int m = bm6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) bm6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                z77 z77Var = (z77) sparseArray.valueAt(i7);
                                soc socVar = ((hgc) z77Var.k.media).poll;
                                int i9 = socVar.close_date;
                                boolean z4 = (i9 == 0 || socVar.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - z77Var.w0) < i8) {
                                            z77Var.w0 = j2;
                                            jbe jbeVar = new jbe();
                                            jbeVar.peer = gg7Var2.n1(z77.E0(z77Var.k));
                                            jbeVar.msg_id = z77Var.j1();
                                            fac facVar = z77Var.k;
                                            if (facVar != null && z77Var.D == 17) {
                                                mfc s1 = z77.s1(facVar);
                                                if (s1 instanceof hgc) {
                                                    j3 = ((hgc) s1).poll.hash;
                                                    jbeVar.poll_hash = j3;
                                                    gg7Var2.getConnectionsManager().sendRequest(jbeVar, new x91(gg7Var2, z4, (byte) 6));
                                                }
                                            }
                                            j3 = 0;
                                            jbeVar.poll_hash = j3;
                                            gg7Var2.getConnectionsManager().sendRequest(jbeVar, new x91(gg7Var2, z4, (byte) 6));
                                        } else if (!z77Var.v0 && !z4) {
                                            sparseArray.remove(z77Var.j1());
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
                                if (Math.abs(j2 - z77Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    gg7Var2.I0 = Math.min(gg7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    bm6Var2.l(bm6Var2.j(i6));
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
                gg7Var2.H0 = bm6Var2.m();
                break;
            default:
                gg7 gg7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    gg7Var3.y4(i10);
                    break;
                } else {
                    gg7Var3.m0 = false;
                    gg7Var3.B();
                    break;
                }
        }
    }
}

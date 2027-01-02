// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class s87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ s87(rd7 rd7Var, int i, byte b) {
        this.a = b;
        this.b = rd7Var;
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
                rd7 rd7Var = this.b;
                int i3 = this.c;
                if ((rd7Var.T1 == null && rd7Var.U1 == null && !rd7Var.R1) || ((i = rd7Var.S1) != 0 && i3 < i)) {
                    xj6 xj6Var = null;
                    Utilities.d.b(new y77(rd7Var, xj6Var, xj6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                rd7 rd7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                xj6 xj6Var2 = rd7Var2.G0;
                int m = xj6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) xj6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                n57 n57Var = (n57) sparseArray.valueAt(i7);
                                aoc aocVar = ((bfc) n57Var.k.media).poll;
                                int i9 = aocVar.close_date;
                                boolean z4 = (i9 == 0 || aocVar.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - n57Var.w0) < i8) {
                                            n57Var.w0 = j2;
                                            obe obeVar = new obe();
                                            obeVar.peer = rd7Var2.n1(n57.E0(n57Var.k));
                                            obeVar.msg_id = n57Var.j1();
                                            a9c a9cVar = n57Var.k;
                                            if (a9cVar != null && n57Var.D == 17) {
                                                fec s1 = n57.s1(a9cVar);
                                                if (s1 instanceof bfc) {
                                                    j3 = ((bfc) s1).poll.hash;
                                                    obeVar.poll_hash = j3;
                                                    rd7Var2.getConnectionsManager().sendRequest(obeVar, new r91(rd7Var2, z4, (byte) 6));
                                                }
                                            }
                                            j3 = 0;
                                            obeVar.poll_hash = j3;
                                            rd7Var2.getConnectionsManager().sendRequest(obeVar, new r91(rd7Var2, z4, (byte) 6));
                                        } else if (!n57Var.v0 && !z4) {
                                            sparseArray.remove(n57Var.j1());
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
                                if (Math.abs(j2 - n57Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    rd7Var2.I0 = Math.min(rd7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    xj6Var2.l(xj6Var2.j(i6));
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
                rd7Var2.H0 = xj6Var2.m();
                break;
            default:
                rd7 rd7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    rd7Var3.y4(i10);
                    break;
                } else {
                    rd7Var3.m0 = false;
                    rd7Var3.B();
                    break;
                }
        }
    }
}

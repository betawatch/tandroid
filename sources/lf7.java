// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ lf7(mk7 mk7Var, int i, byte b) {
        this.a = b;
        this.b = mk7Var;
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
                mk7 mk7Var = this.b;
                int i3 = this.c;
                if ((mk7Var.T1 == null && mk7Var.U1 == null && !mk7Var.R1) || ((i = mk7Var.S1) != 0 && i3 < i)) {
                    sp6 sp6Var = null;
                    Utilities.d.b(new gj7(mk7Var, sp6Var, sp6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                mk7 mk7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                sp6 sp6Var2 = mk7Var2.G0;
                int m = sp6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) sp6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                dc7 dc7Var = (dc7) sparseArray.valueAt(i7);
                                gmc gmcVar = ((TLRPC.TL_messageMediaPoll) dc7Var.k.media).poll;
                                int i9 = gmcVar.close_date;
                                boolean z4 = (i9 == 0 || gmcVar.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - dc7Var.w0) < i8) {
                                            dc7Var.w0 = j2;
                                            i2e i2eVar = new i2e();
                                            i2eVar.peer = mk7Var2.n1(dc7.E0(dc7Var.k));
                                            i2eVar.msg_id = dc7Var.j1();
                                            TLRPC.Message message = dc7Var.k;
                                            if (message != null && dc7Var.D == 17) {
                                                TLRPC.MessageMedia s1 = dc7.s1(message);
                                                if (s1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) s1).poll.hash;
                                                    i2eVar.poll_hash = j3;
                                                    mk7Var2.getConnectionsManager().sendRequest(i2eVar, new la1(mk7Var2, z4, (byte) 6));
                                                }
                                            }
                                            j3 = 0;
                                            i2eVar.poll_hash = j3;
                                            mk7Var2.getConnectionsManager().sendRequest(i2eVar, new la1(mk7Var2, z4, (byte) 6));
                                        } else if (!dc7Var.v0 && !z4) {
                                            sparseArray.remove(dc7Var.j1());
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
                                if (Math.abs(j2 - dc7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    mk7Var2.I0 = Math.min(mk7Var2.I0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    sp6Var2.l(sp6Var2.j(i6));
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
                mk7Var2.H0 = sp6Var2.m();
                break;
            default:
                mk7 mk7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    mk7Var3.y4(i10);
                    break;
                } else {
                    mk7Var3.m0 = false;
                    mk7Var3.B();
                    break;
                }
        }
    }
}

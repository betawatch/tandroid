// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollResults;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class rf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rf7(pk7 pk7Var, int i, byte b) {
        this.a = b;
        this.b = pk7Var;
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
                pk7 pk7Var = this.b;
                int i3 = this.c;
                if ((pk7Var.Q1 == null && pk7Var.R1 == null && !pk7Var.O1) || ((i = pk7Var.P1) != 0 && i3 < i)) {
                    kp6 kp6Var = null;
                    Utilities.d.b(new jj7(pk7Var, kp6Var, kp6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                pk7 pk7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                kp6 kp6Var2 = pk7Var2.D0;
                int m = kp6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) kp6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                fc7 fc7Var = (fc7) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) fc7Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - fc7Var.w0) < i8) {
                                            fc7Var.w0 = j2;
                                            TLMethod_messages_getPollResults tLMethod_messages_getPollResults = new TLMethod_messages_getPollResults();
                                            tLMethod_messages_getPollResults.peer = pk7Var2.l1(fc7.E0(fc7Var.k));
                                            tLMethod_messages_getPollResults.msg_id = fc7Var.i1();
                                            TLRPC.Message message = fc7Var.k;
                                            if (message != null && fc7Var.D == 17) {
                                                TLRPC.MessageMedia r1 = fc7.r1(message);
                                                if (r1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) r1).poll.hash;
                                                    tLMethod_messages_getPollResults.poll_hash = j3;
                                                    pk7Var2.getConnectionsManager().sendRequest(tLMethod_messages_getPollResults, new ca1((byte) 6, pk7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tLMethod_messages_getPollResults.poll_hash = j3;
                                            pk7Var2.getConnectionsManager().sendRequest(tLMethod_messages_getPollResults, new ca1((byte) 6, pk7Var2, z4));
                                        } else if (!fc7Var.v0 && !z4) {
                                            sparseArray.remove(fc7Var.i1());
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
                                if (Math.abs(j2 - fc7Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    pk7Var2.F0 = Math.min(pk7Var2.F0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    kp6Var2.l(kp6Var2.j(i6));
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
                pk7Var2.E0 = kp6Var2.m();
                break;
            default:
                pk7 pk7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    pk7Var3.w4(i10);
                    break;
                } else {
                    pk7Var3.j0 = false;
                    pk7Var3.B();
                    break;
                }
        }
    }
}

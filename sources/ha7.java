// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ha7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ha7(ef7 ef7Var, int i, byte b) {
        this.a = b;
        this.b = ef7Var;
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
                ef7 ef7Var = this.b;
                int i3 = this.c;
                if ((ef7Var.O1 == null && ef7Var.P1 == null && !ef7Var.M1) || ((i = ef7Var.N1) != 0 && i3 < i)) {
                    ik6 ik6Var = null;
                    Utilities.d.c(new m97(ef7Var, ik6Var, ik6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                ef7 ef7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                ik6 ik6Var2 = ef7Var2.B0;
                int m = ik6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) ik6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                a77 a77Var = (a77) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) a77Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - a77Var.w0) < i8) {
                                            a77Var.w0 = j2;
                                            TLRPC.TL_messages_getPollResults tL_messages_getPollResults = new TLRPC.TL_messages_getPollResults();
                                            tL_messages_getPollResults.peer = ef7Var2.j1(a77.B0(a77Var.k));
                                            tL_messages_getPollResults.msg_id = a77Var.e1();
                                            TLRPC.Message message = a77Var.k;
                                            if (message != null && a77Var.D == 17) {
                                                TLRPC.MessageMedia n1 = a77.n1(message);
                                                if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) n1).poll.hash;
                                                    tL_messages_getPollResults.poll_hash = j3;
                                                    ef7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new s81((byte) 6, ef7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tL_messages_getPollResults.poll_hash = j3;
                                            ef7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new s81((byte) 6, ef7Var2, z4));
                                        } else if (!a77Var.v0 && !z4) {
                                            sparseArray.remove(a77Var.e1());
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
                                if (Math.abs(j2 - a77Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    ef7Var2.D0 = Math.min(ef7Var2.D0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    ik6Var2.l(ik6Var2.j(i6));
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
                ef7Var2.C0 = ik6Var2.m();
                break;
            default:
                ef7 ef7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    ef7Var3.t4(i10);
                    break;
                } else {
                    ef7Var3.h0 = false;
                    ef7Var3.B();
                    break;
                }
        }
    }
}

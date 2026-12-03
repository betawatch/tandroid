// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class bc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ bc7(ah7 ah7Var, int i, byte b) {
        this.a = b;
        this.b = ah7Var;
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
                ah7 ah7Var = this.b;
                int i3 = this.c;
                if ((ah7Var.Q1 == null && ah7Var.R1 == null && !ah7Var.O1) || ((i = ah7Var.P1) != 0 && i3 < i)) {
                    bm6 bm6Var = null;
                    Utilities.d.b(new vf7(ah7Var, bm6Var, bm6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                ah7 ah7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                bm6 bm6Var2 = ah7Var2.D0;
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
                                u87 u87Var = (u87) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) u87Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - u87Var.w0) < i8) {
                                            u87Var.w0 = j2;
                                            TLRPC.TL_messages_getPollResults tL_messages_getPollResults = new TLRPC.TL_messages_getPollResults();
                                            tL_messages_getPollResults.peer = ah7Var2.j1(u87.B0(u87Var.k));
                                            tL_messages_getPollResults.msg_id = u87Var.f1();
                                            TLRPC.Message message = u87Var.k;
                                            if (message != null && u87Var.D == 17) {
                                                TLRPC.MessageMedia o1 = u87.o1(message);
                                                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) o1).poll.hash;
                                                    tL_messages_getPollResults.poll_hash = j3;
                                                    ah7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new r91((byte) 6, ah7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tL_messages_getPollResults.poll_hash = j3;
                                            ah7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new r91((byte) 6, ah7Var2, z4));
                                        } else if (!u87Var.v0 && !z4) {
                                            sparseArray.remove(u87Var.f1());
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
                                if (Math.abs(j2 - u87Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    ah7Var2.F0 = Math.min(ah7Var2.F0, System.currentTimeMillis() - ((5 - i5) * 1000));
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
                ah7Var2.E0 = bm6Var2.m();
                break;
            default:
                ah7 ah7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    ah7Var3.u4(i10);
                    break;
                } else {
                    ah7Var3.j0 = false;
                    ah7Var3.B();
                    break;
                }
        }
    }
}

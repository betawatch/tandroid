// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class mc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ mc7(kh7 kh7Var, int i, byte b) {
        this.a = b;
        this.b = kh7Var;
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
                kh7 kh7Var = this.b;
                int i3 = this.c;
                if ((kh7Var.Q1 == null && kh7Var.R1 == null && !kh7Var.O1) || ((i = kh7Var.P1) != 0 && i3 < i)) {
                    lm6 lm6Var = null;
                    Utilities.d.b(new fg7(kh7Var, lm6Var, lm6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                kh7 kh7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                lm6 lm6Var2 = kh7Var2.D0;
                int m = lm6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) lm6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                e97 e97Var = (e97) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) e97Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - e97Var.w0) < i8) {
                                            e97Var.w0 = j2;
                                            TLRPC.TL_messages_getPollResults tL_messages_getPollResults = new TLRPC.TL_messages_getPollResults();
                                            tL_messages_getPollResults.peer = kh7Var2.j1(e97.B0(e97Var.k));
                                            tL_messages_getPollResults.msg_id = e97Var.f1();
                                            TLRPC.Message message = e97Var.k;
                                            if (message != null && e97Var.D == 17) {
                                                TLRPC.MessageMedia o1 = e97.o1(message);
                                                if (o1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) o1).poll.hash;
                                                    tL_messages_getPollResults.poll_hash = j3;
                                                    kh7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new r91((byte) 6, kh7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tL_messages_getPollResults.poll_hash = j3;
                                            kh7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new r91((byte) 6, kh7Var2, z4));
                                        } else if (!e97Var.v0 && !z4) {
                                            sparseArray.remove(e97Var.f1());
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
                                if (Math.abs(j2 - e97Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    kh7Var2.F0 = Math.min(kh7Var2.F0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    lm6Var2.l(lm6Var2.j(i6));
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
                kh7Var2.E0 = lm6Var2.m();
                break;
            default:
                kh7 kh7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    kh7Var3.u4(i10);
                    break;
                } else {
                    kh7Var3.j0 = false;
                    kh7Var3.B();
                    break;
                }
        }
    }
}

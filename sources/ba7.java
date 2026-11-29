// default package

import android.os.SystemClock;
import android.util.SparseArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ba7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye7 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ba7(ye7 ye7Var, int i, byte b) {
        this.a = b;
        this.b = ye7Var;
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
                ye7 ye7Var = this.b;
                int i3 = this.c;
                if ((ye7Var.O1 == null && ye7Var.P1 == null && !ye7Var.M1) || ((i = ye7Var.N1) != 0 && i3 < i)) {
                    zj6 zj6Var = null;
                    Utilities.d.c(new g97(ye7Var, zj6Var, zj6Var, (byte) 2));
                    break;
                }
                break;
            case 2:
                ye7 ye7Var2 = this.b;
                int i4 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                zj6 zj6Var2 = ye7Var2.B0;
                int m = zj6Var2.m();
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i6 = 0;
                while (i6 < m) {
                    SparseArray sparseArray = (SparseArray) zj6Var2.n(i6);
                    if (sparseArray == null) {
                        z = z3;
                        j = elapsedRealtime;
                    } else {
                        int size = sparseArray.size();
                        int i7 = i2;
                        while (true) {
                            int i8 = 1000;
                            if (i7 < size) {
                                s67 s67Var = (s67) sparseArray.valueAt(i7);
                                TLRPC.Poll poll = ((TLRPC.TL_messageMediaPoll) s67Var.k.media).poll;
                                int i9 = poll.close_date;
                                boolean z4 = (i9 == 0 || poll.closed) ? false : z3;
                                if (z4) {
                                    if (i9 <= i4) {
                                        z2 = z3;
                                        j2 = elapsedRealtime;
                                        boolean z5 = z2;
                                        if (Math.abs(j2 - s67Var.w0) < i8) {
                                            s67Var.w0 = j2;
                                            TLRPC.TL_messages_getPollResults tL_messages_getPollResults = new TLRPC.TL_messages_getPollResults();
                                            tL_messages_getPollResults.peer = ye7Var2.k1(s67.B0(s67Var.k));
                                            tL_messages_getPollResults.msg_id = s67Var.e1();
                                            TLRPC.Message message = s67Var.k;
                                            if (message != null && s67Var.D == 17) {
                                                TLRPC.MessageMedia n1 = s67.n1(message);
                                                if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                                                    j3 = ((TLRPC.TL_messageMediaPoll) n1).poll.hash;
                                                    tL_messages_getPollResults.poll_hash = j3;
                                                    ye7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new t91((byte) 6, ye7Var2, z4));
                                                }
                                            }
                                            j3 = 0;
                                            tL_messages_getPollResults.poll_hash = j3;
                                            ye7Var2.getConnectionsManager().sendRequest(tL_messages_getPollResults, new t91((byte) 6, ye7Var2, z4));
                                        } else if (!s67Var.v0 && !z4) {
                                            sparseArray.remove(s67Var.e1());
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
                                if (Math.abs(j2 - s67Var.w0) < i8) {
                                }
                                i7++;
                                z3 = z52;
                                elapsedRealtime = j2;
                            } else {
                                z = z3;
                                j = elapsedRealtime;
                                if (i5 < 5) {
                                    ye7Var2.D0 = Math.min(ye7Var2.D0, System.currentTimeMillis() - ((5 - i5) * 1000));
                                }
                                if (sparseArray.size() == 0) {
                                    zj6Var2.l(zj6Var2.j(i6));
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
                ye7Var2.C0 = zj6Var2.m();
                break;
            default:
                ye7 ye7Var3 = this.b;
                int i10 = this.c;
                if (i10 != 1) {
                    ye7Var3.u4(i10);
                    break;
                } else {
                    ye7Var3.h0 = false;
                    ye7Var3.B();
                    break;
                }
        }
    }
}

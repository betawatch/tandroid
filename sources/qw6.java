// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class qw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py6 b;
    public final /* synthetic */ long c;

    public /* synthetic */ qw6(py6 py6Var, long j, byte b) {
        this.a = b;
        this.b = py6Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        py6 py6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                to6 to6Var = py6Var.z1;
                ArrayList arrayList = (ArrayList) to6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i2);
                        int i3 = py6Var.currentAccount;
                        yl7 a = yl7.a(j, ab7.c2(i3, message, bf2.b0(i3, j), false));
                        py6Var.A1.remove(a);
                        py6Var.getNotificationCenter().k(72, null, a);
                    }
                }
                to6Var.l(j);
                break;
            case 1:
                py6 py6Var2 = this.b;
                ArrayList[] arrayListArr = py6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                py6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = py6Var2.q0;
                ArrayList[] arrayListArr2 = py6Var2.t0;
                jArr[0] = py6Var2.q(arrayListArr2[0], false);
                py6Var2.getNotificationCenter().k(65, new Object[0]);
                py6Var2.K1(false, arrayListArr2[0], arrayListArr[0], py6Var2.r0[0], jArr[0], py6Var2.s0);
                break;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final py6 py6Var3 = this.b;
                py6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = py6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && py6Var3.getUserConfig().E != 0) {
                        d = i - py6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    bg4.g(e, true);
                }
                final double d2 = d;
                bm.f3(new Runnable() { // from class: ow6
                    @Override // java.lang.Runnable
                    public final void run() {
                        py6 py6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            py6Var4 = py6.this;
                            int size = py6Var4.j1.size();
                            j3 = j2;
                            if (i5 >= size) {
                                tL_topPeer = null;
                                break;
                            }
                            tL_topPeer = (TLRPC.TL_topPeer) py6Var4.j1.get(i5);
                            if (tL_topPeer.peer.user_id == j3) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (tL_topPeer == null) {
                            tL_topPeer = new TLRPC.TL_topPeer();
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            tL_topPeer.peer = tL_peerUser;
                            tL_peerUser.user_id = j3;
                            py6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / py6Var4.getMessagesController().U2) + tL_topPeer.rating;
                        Collections.sort(py6Var4.j1, new tf6((byte) 7));
                        py6Var4.getMessagesStorage().a.b(new hx6(py6Var4, j3, 0, tL_topPeer.rating));
                        py6Var4.getNotificationCenter().k(rv7.U0, new Object[0]);
                    }
                });
                break;
            default:
                py6Var.q1.l(j);
                break;
        }
    }
}

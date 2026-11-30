// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class or6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot6 b;
    public final /* synthetic */ long c;

    public /* synthetic */ or6(ot6 ot6Var, long j, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        ot6 ot6Var = this.b;
        long j = this.c;
        switch (b) {
            case 0:
                ej6 ej6Var = ot6Var.z1;
                ArrayList arrayList = (ArrayList) ej6Var.f(j);
                if (arrayList != null) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i2);
                        int i3 = ot6Var.currentAccount;
                        qg7 a = qg7.a(j, y57.b2(i3, message, fd2.b0(i3, j), false));
                        ot6Var.A1.remove(a);
                        ot6Var.getNotificationCenter().k(70, null, a);
                    }
                }
                ej6Var.l(j);
                break;
            case 1:
                ot6 ot6Var2 = this.b;
                ArrayList[] arrayListArr = ot6Var2.v0;
                arrayListArr[0].remove(Long.valueOf(j));
                ot6Var2.w0[0].remove(Long.valueOf(j));
                long[] jArr = ot6Var2.q0;
                ArrayList[] arrayListArr2 = ot6Var2.t0;
                jArr[0] = ot6Var2.q(arrayListArr2[0], false);
                ot6Var2.getNotificationCenter().k(63, new Object[0]);
                ot6Var2.K1(false, arrayListArr2[0], arrayListArr[0], ot6Var2.r0[0], jArr[0], ot6Var2.s0);
                break;
            case 2:
                final long j2 = this.c;
                int i4 = 0;
                final ot6 ot6Var3 = this.b;
                ot6Var3.getClass();
                double d = 0.0d;
                try {
                    SQLiteCursor queryFinalized = ot6Var3.getMessagesStorage().b.queryFinalized(String.format(Locale.US, "SELECT (SELECT mid FROM messages_v2 WHERE uid = %1$d AND out = 1 ORDER BY mid DESC LIMIT 1), (SELECT MAX(+date) FROM messages_v2 WHERE uid = %1$d AND out = 1)", Long.valueOf(j2)), new Object[0]);
                    if (queryFinalized.next()) {
                        i4 = queryFinalized.intValue(0);
                        i = queryFinalized.intValue(1);
                    } else {
                        i = 0;
                    }
                    queryFinalized.dispose();
                    if (i4 > 0 && ot6Var3.getUserConfig().E != 0) {
                        d = i - ot6Var3.getUserConfig().E;
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                final double d2 = d;
                gl.d3(new Runnable() { // from class: mr6
                    @Override // java.lang.Runnable
                    public final void run() {
                        ot6 ot6Var4;
                        long j3;
                        TLRPC.TL_topPeer tL_topPeer;
                        int i5 = 0;
                        while (true) {
                            ot6Var4 = ot6.this;
                            int size = ot6Var4.j1.size();
                            j3 = j2;
                            if (i5 >= size) {
                                tL_topPeer = null;
                                break;
                            }
                            tL_topPeer = (TLRPC.TL_topPeer) ot6Var4.j1.get(i5);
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
                            ot6Var4.j1.add(tL_topPeer);
                        }
                        tL_topPeer.rating = Math.exp(d2 / ot6Var4.getMessagesController().S2) + tL_topPeer.rating;
                        Collections.sort(ot6Var4.j1, new am6((byte) 6));
                        ot6Var4.getMessagesStorage().a.c(new gs6(ot6Var4, j3, 0, tL_topPeer.rating));
                        ot6Var4.getNotificationCenter().k(ep7.S0, new Object[0]);
                    }
                });
                break;
            default:
                ot6Var.q1.l(j);
                break;
        }
    }
}

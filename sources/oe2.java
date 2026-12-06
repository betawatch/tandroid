// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oe2 implements Runnable {
    public final /* synthetic */ qe2 a;

    public oe2(qe2 qe2Var) {
        this.a = qe2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        qe2 qe2Var = this.a;
        qm6 qm6Var = qe2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < qm6Var.m()) {
            long j = qm6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) qm6Var.f(j)).lastSpeakTime >= 500) {
                qm6Var.l(j);
                k5 k5Var = qe2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = qh7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = er8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    qh7 s1 = qh7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = er8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (qm6Var.m() > 0) {
            ul.f3(qe2Var.Q, 550L);
        }
        if (z) {
            yt7.f(qe2Var.C.a).k(yt7.z2, Long.valueOf(qe2Var.c), Long.valueOf(qe2Var.b.id), Boolean.FALSE);
        }
    }
}

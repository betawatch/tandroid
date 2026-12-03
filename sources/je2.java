// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class je2 implements Runnable {
    public final /* synthetic */ le2 a;

    public je2(le2 le2Var) {
        this.a = le2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        le2 le2Var = this.a;
        zl6 zl6Var = le2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < zl6Var.m()) {
            long j = zl6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) zl6Var.f(j)).lastSpeakTime >= 500) {
                zl6Var.l(j);
                k5 k5Var = le2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = yg7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = np8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    yg7 s1 = yg7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = np8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (zl6Var.m() > 0) {
            ol.e3(le2Var.Q, 550L);
        }
        if (z) {
            ds7.f(le2Var.C.a).k(ds7.x2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
        }
    }
}

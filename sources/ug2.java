// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ug2 implements Runnable {
    public final /* synthetic */ wg2 a;

    public ug2(wg2 wg2Var) {
        this.a = wg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        wg2 wg2Var = this.a;
        fv6 fv6Var = wg2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < fv6Var.m()) {
            long j = fv6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) fv6Var.f(j)).lastSpeakTime >= 500) {
                fv6Var.l(j);
                k5 k5Var = wg2Var.C;
                if (j > 0) {
                    TLRPC.User b2 = kq7.w1(k5Var.a).b2(Long.valueOf(j));
                    StringBuilder o = g19.o(j, "remove from speaking ", " ");
                    o.append(b2 != null ? b2.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    kq7 w1 = kq7.w1(k5Var.a);
                    i = i2;
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
                    StringBuilder o2 = g19.o(j, "remove from speaking ", " ");
                    o2.append(O0 != null ? O0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (fv6Var.m() > 0) {
            an.i3(wg2Var.Q, 550L);
        }
        if (z) {
            e38.f(wg2Var.C.a).k(e38.z2, Long.valueOf(wg2Var.c), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
        }
    }
}

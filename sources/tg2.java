// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tg2 implements Runnable {
    public final /* synthetic */ vg2 a;

    public tg2(vg2 vg2Var) {
        this.a = vg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        vg2 vg2Var = this.a;
        dv6 dv6Var = vg2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < dv6Var.m()) {
            long j = dv6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) dv6Var.f(j)).lastSpeakTime >= 500) {
                dv6Var.l(j);
                k5 k5Var = vg2Var.C;
                if (j > 0) {
                    TLRPC.User b2 = wp7.w1(k5Var.a).b2(Long.valueOf(j));
                    StringBuilder o = g09.o(j, "remove from speaking ", " ");
                    o.append(b2 != null ? b2.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    wp7 w1 = wp7.w1(k5Var.a);
                    i = i2;
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
                    StringBuilder o2 = g09.o(j, "remove from speaking ", " ");
                    o2.append(O0 != null ? O0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (dv6Var.m() > 0) {
            an.i3(vg2Var.Q, 550L);
        }
        if (z) {
            q28.f(vg2Var.C.a).k(q28.z2, Long.valueOf(vg2Var.c), Long.valueOf(vg2Var.b.id), Boolean.FALSE);
        }
    }
}

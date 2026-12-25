// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bh2 implements Runnable {
    public final /* synthetic */ dh2 a;

    public bh2(dh2 dh2Var) {
        this.a = dh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        dh2 dh2Var = this.a;
        jv6 jv6Var = dh2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < jv6Var.m()) {
            long j = jv6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) jv6Var.f(j)).lastSpeakTime >= 500) {
                jv6Var.l(j);
                k5 k5Var = dh2Var.C;
                if (j > 0) {
                    TLRPC.User b2 = cq7.w1(k5Var.a).b2(Long.valueOf(j));
                    StringBuilder o = k09.o(j, "remove from speaking ", " ");
                    o.append(b2 != null ? b2.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    cq7 w1 = cq7.w1(k5Var.a);
                    i = i2;
                    TLRPC.Chat O0 = w1.O0(Long.valueOf(-j));
                    StringBuilder o2 = k09.o(j, "remove from speaking ", " ");
                    o2.append(O0 != null ? O0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (jv6Var.m() > 0) {
            cn.h3(dh2Var.Q, 550L);
        }
        if (z) {
            v28.f(dh2Var.C.a).k(v28.z2, Long.valueOf(dh2Var.c), Long.valueOf(dh2Var.b.id), Boolean.FALSE);
        }
    }
}

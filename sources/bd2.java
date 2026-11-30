// default package

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class bd2 implements Runnable {
    public final /* synthetic */ dd2 a;

    public bd2(dd2 dd2Var) {
        this.a = dd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        dd2 dd2Var = this.a;
        ej6 ej6Var = dd2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < ej6Var.m()) {
            long j = ej6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) ej6Var.f(j)).lastSpeakTime >= 500) {
                ej6Var.l(j);
                k5 k5Var = dd2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = ce7.s1(k5Var.a).X1(Long.valueOf(j));
                    ks2.x(km8.o(j, "remove from speaking ", " "), X1 != null ? X1.first_name : null, "GroupCall");
                    i = i2;
                } else {
                    ce7 s1 = ce7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    ks2.x(km8.o(j, "remove from speaking ", " "), M0 != null ? M0.title : null, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (ej6Var.m() > 0) {
            gl.e3(dd2Var.Q, 550L);
        }
        if (z) {
            ep7.f(dd2Var.C.a).k(ep7.y2, Long.valueOf(dd2Var.c), Long.valueOf(dd2Var.b.id), Boolean.FALSE);
        }
    }
}

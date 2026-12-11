// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class re2 implements Runnable {
    public final /* synthetic */ te2 a;

    public re2(te2 te2Var) {
        this.a = te2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        te2 te2Var = this.a;
        vn6 vn6Var = te2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < vn6Var.m()) {
            long j = vn6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) vn6Var.f(j)).lastSpeakTime >= 500) {
                vn6Var.l(j);
                k5 k5Var = te2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = li7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = zr8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    li7 s1 = li7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = zr8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (vn6Var.m() > 0) {
            am.g3(te2Var.Q, 550L);
        }
        if (z) {
            ru7.f(te2Var.C.a).k(ru7.z2, Long.valueOf(te2Var.c), Long.valueOf(te2Var.b.id), Boolean.FALSE);
        }
    }
}

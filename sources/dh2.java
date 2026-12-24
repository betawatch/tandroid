// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dh2 implements Runnable {
    public final /* synthetic */ fh2 a;

    public dh2(fh2 fh2Var) {
        this.a = fh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        fh2 fh2Var = this.a;
        mv6 mv6Var = fh2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < mv6Var.m()) {
            long j = mv6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) mv6Var.f(j)).lastSpeakTime >= 500) {
                mv6Var.l(j);
                k5 k5Var = fh2Var.C;
                if (j > 0) {
                    TLRPC.User a2 = pq7.v1(k5Var.a).a2(Long.valueOf(j));
                    StringBuilder o = j19.o(j, "remove from speaking ", " ");
                    o.append(a2 != null ? a2.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    pq7 v1 = pq7.v1(k5Var.a);
                    i = i2;
                    TLRPC.Chat N0 = v1.N0(Long.valueOf(-j));
                    StringBuilder o2 = j19.o(j, "remove from speaking ", " ");
                    o2.append(N0 != null ? N0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (mv6Var.m() > 0) {
            cn.h3(fh2Var.Q, 550L);
        }
        if (z) {
            j38.f(fh2Var.C.a).k(j38.z2, Long.valueOf(fh2Var.c), Long.valueOf(fh2Var.b.id), Boolean.FALSE);
        }
    }
}

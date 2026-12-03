// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        am6 am6Var = le2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < am6Var.m()) {
            long j = am6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) am6Var.f(j)).lastSpeakTime >= 500) {
                am6Var.l(j);
                k5 k5Var = le2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = zg7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = op8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    zg7 s1 = zg7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = op8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (am6Var.m() > 0) {
            ol.e3(le2Var.Q, 550L);
        }
        if (z) {
            es7.f(le2Var.C.a).k(es7.x2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
        }
    }
}

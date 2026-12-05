// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        lm6 lm6Var = le2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < lm6Var.m()) {
            long j = lm6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) lm6Var.f(j)).lastSpeakTime >= 500) {
                lm6Var.l(j);
                k5 k5Var = le2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = kh7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = xq8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    kh7 s1 = kh7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = xq8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (lm6Var.m() > 0) {
            pl.f3(le2Var.Q, 550L);
        }
        if (z) {
            rt7.f(le2Var.C.a).k(rt7.z2, Long.valueOf(le2Var.c), Long.valueOf(le2Var.b.id), Boolean.FALSE);
        }
    }
}

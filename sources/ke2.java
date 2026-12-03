// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ke2 implements Runnable {
    public final /* synthetic */ me2 a;

    public ke2(me2 me2Var) {
        this.a = me2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        me2 me2Var = this.a;
        bm6 bm6Var = me2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < bm6Var.m()) {
            long j = bm6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) bm6Var.f(j)).lastSpeakTime >= 500) {
                bm6Var.l(j);
                k5 k5Var = me2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = ah7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = op8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    ah7 s1 = ah7.s1(k5Var.a);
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
        if (bm6Var.m() > 0) {
            pl.f3(me2Var.Q, 550L);
        }
        if (z) {
            es7.f(me2Var.C.a).k(es7.x2, Long.valueOf(me2Var.c), Long.valueOf(me2Var.b.id), Boolean.FALSE);
        }
    }
}

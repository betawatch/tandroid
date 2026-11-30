// default package

import android.os.SystemClock;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cd2 implements Runnable {
    public final /* synthetic */ ed2 a;

    public cd2(ed2 ed2Var) {
        this.a = ed2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ed2 ed2Var = this.a;
        ik6 ik6Var = ed2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < ik6Var.m()) {
            long j = ik6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) ik6Var.f(j)).lastSpeakTime >= 500) {
                ik6Var.l(j);
                k5 k5Var = ed2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = ef7.s1(k5Var.a).X1(Long.valueOf(j));
                    ls2.w(tn8.o(j, "remove from speaking ", " "), X1 != null ? X1.first_name : null, "GroupCall");
                    i = i2;
                } else {
                    ef7 s1 = ef7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    ls2.w(tn8.o(j, "remove from speaking ", " "), M0 != null ? M0.title : null, "GroupCall");
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (ik6Var.m() > 0) {
            hl.e3(ed2Var.Q, 550L);
        }
        if (z) {
            lq7.f(ed2Var.C.a).k(lq7.x2, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
        }
    }
}

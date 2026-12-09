// default package

import android.os.SystemClock;
import android.util.Log;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class se2 implements Runnable {
    public final /* synthetic */ ue2 a;

    public se2(ue2 ue2Var) {
        this.a = ue2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ue2 ue2Var = this.a;
        wn6 wn6Var = ue2Var.P;
        long uptimeMillis = SystemClock.uptimeMillis();
        int i2 = 0;
        boolean z = false;
        while (i2 < wn6Var.m()) {
            long j = wn6Var.j(i2);
            if (uptimeMillis - ((TLRPC.GroupCallParticipant) wn6Var.f(j)).lastSpeakTime >= 500) {
                wn6Var.l(j);
                k5 k5Var = ue2Var.C;
                if (j > 0) {
                    TLRPC.User X1 = xi7.s1(k5Var.a).X1(Long.valueOf(j));
                    StringBuilder o = js8.o(j, "remove from speaking ", " ");
                    o.append(X1 != null ? X1.first_name : null);
                    Log.d("GroupCall", o.toString());
                    i = i2;
                } else {
                    xi7 s1 = xi7.s1(k5Var.a);
                    i = i2;
                    TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
                    StringBuilder o2 = js8.o(j, "remove from speaking ", " ");
                    o2.append(M0 != null ? M0.title : null);
                    Log.d("GroupCall", o2.toString());
                }
                i2 = i - 1;
                z = true;
            }
            i2++;
        }
        if (wn6Var.m() > 0) {
            bm.g3(ue2Var.Q, 550L);
        }
        if (z) {
            dv7.f(ue2Var.C.a).k(dv7.z2, Long.valueOf(ue2Var.c), Long.valueOf(ue2Var.b.id), Boolean.FALSE);
        }
    }
}

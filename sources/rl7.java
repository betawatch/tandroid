// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rl7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ rl7(kq7 kq7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = kq7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dq7 dq7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj;
                fv6 fv6Var = kq7Var.O1;
                HashMap hashMap = kq7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    dq7Var = (dq7) hashMap.get(j2 + "_" + j3);
                } else {
                    dq7Var = (dq7) fv6Var.f(j2);
                }
                if (dq7Var == null) {
                    dq7Var = new dq7();
                    dq7Var.a = j2;
                    dq7Var.b = j3;
                    dq7Var.c = j;
                    dq7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, dq7Var);
                            kq7Var.P1.add(dq7Var);
                        } else {
                            fv6Var.k(j2, dq7Var);
                            kq7Var.N1.add(dq7Var);
                        }
                    }
                }
                dq7Var.e = this.b;
                dq7Var.d = this.d;
                if (z) {
                    kq7Var.P(dq7Var);
                    break;
                }
                break;
            default:
                jrb jrbVar = (jrb) obj;
                if (!jrbVar.i) {
                    int i = jrbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            jrbVar.h(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (jrbVar.m == i3) {
                                jrbVar.m = -1;
                            }
                            jrbVar.A = false;
                            jrbVar.o();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ rl7(jrb jrbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = jrbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cl7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ cl7(wp7 wp7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = wp7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        pp7 pp7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                wp7 wp7Var = (wp7) obj;
                dv6 dv6Var = wp7Var.O1;
                HashMap hashMap = wp7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    pp7Var = (pp7) hashMap.get(j2 + "_" + j3);
                } else {
                    pp7Var = (pp7) dv6Var.f(j2);
                }
                if (pp7Var == null) {
                    pp7Var = new pp7();
                    pp7Var.a = j2;
                    pp7Var.b = j3;
                    pp7Var.c = j;
                    pp7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, pp7Var);
                            wp7Var.P1.add(pp7Var);
                        } else {
                            dv6Var.k(j2, pp7Var);
                            wp7Var.N1.add(pp7Var);
                        }
                    }
                }
                pp7Var.e = this.b;
                pp7Var.d = this.d;
                if (z) {
                    wp7Var.P(pp7Var);
                    break;
                }
                break;
            default:
                kqb kqbVar = (kqb) obj;
                if (!kqbVar.i) {
                    int i = kqbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            kqbVar.h(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (kqbVar.m == i3) {
                                kqbVar.m = -1;
                            }
                            kqbVar.A = false;
                            kqbVar.o();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ cl7(kqb kqbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = kqbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

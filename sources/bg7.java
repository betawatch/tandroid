// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bg7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ bg7(pk7 pk7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = pk7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ik7 ik7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) obj;
                kp6 kp6Var = pk7Var.L1;
                HashMap hashMap = pk7Var.N1;
                long j3 = this.e;
                if (j3 != 0) {
                    ik7Var = (ik7) hashMap.get(j2 + "_" + j3);
                } else {
                    ik7Var = (ik7) kp6Var.f(j2);
                }
                if (ik7Var == null) {
                    ik7Var = new ik7();
                    ik7Var.a = j2;
                    ik7Var.b = j3;
                    ik7Var.c = j;
                    ik7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, ik7Var);
                            pk7Var.M1.add(ik7Var);
                        } else {
                            kp6Var.k(j2, ik7Var);
                            pk7Var.K1.add(ik7Var);
                        }
                    }
                }
                ik7Var.e = this.b;
                ik7Var.d = this.d;
                if (z) {
                    pk7Var.P(ik7Var);
                    break;
                }
                break;
            default:
                wjb wjbVar = (wjb) obj;
                if (!wjbVar.i) {
                    int i = wjbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            wjbVar.h(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (wjbVar.m == i3) {
                                wjbVar.m = -1;
                            }
                            wjbVar.A = false;
                            wjbVar.o();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ bg7(wjb wjbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = wjbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

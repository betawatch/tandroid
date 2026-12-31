// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class qb7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qb7(gg7 gg7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = gg7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yf7 yf7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) obj;
                bm6 bm6Var = gg7Var.O1;
                HashMap hashMap = gg7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    yf7Var = (yf7) hashMap.get(j2 + "_" + j3);
                } else {
                    yf7Var = (yf7) bm6Var.f(j2);
                }
                if (yf7Var == null) {
                    yf7Var = new yf7();
                    yf7Var.a = j2;
                    yf7Var.b = j3;
                    yf7Var.c = j;
                    yf7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, yf7Var);
                            gg7Var.P1.add(yf7Var);
                        } else {
                            bm6Var.k(j2, yf7Var);
                            gg7Var.N1.add(yf7Var);
                        }
                    }
                }
                yf7Var.e = this.b;
                yf7Var.d = this.d;
                if (z) {
                    gg7Var.P(yf7Var);
                    break;
                }
                break;
            default:
                qab qabVar = (qab) obj;
                if (!qabVar.i) {
                    int i = qabVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            qabVar.j(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (qabVar.m == i3) {
                                qabVar.m = -1;
                            }
                            qabVar.A = false;
                            qabVar.q();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ qb7(qab qabVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = qabVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

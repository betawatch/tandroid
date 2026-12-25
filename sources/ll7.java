// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ll7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ll7(cq7 cq7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = cq7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vp7 vp7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                cq7 cq7Var = (cq7) obj;
                jv6 jv6Var = cq7Var.O1;
                HashMap hashMap = cq7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    vp7Var = (vp7) hashMap.get(j2 + "_" + j3);
                } else {
                    vp7Var = (vp7) jv6Var.f(j2);
                }
                if (vp7Var == null) {
                    vp7Var = new vp7();
                    vp7Var.a = j2;
                    vp7Var.b = j3;
                    vp7Var.c = j;
                    vp7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, vp7Var);
                            cq7Var.P1.add(vp7Var);
                        } else {
                            jv6Var.k(j2, vp7Var);
                            cq7Var.N1.add(vp7Var);
                        }
                    }
                }
                vp7Var.e = this.b;
                vp7Var.d = this.d;
                if (z) {
                    cq7Var.P(vp7Var);
                    break;
                }
                break;
            default:
                rqb rqbVar = (rqb) obj;
                if (!rqbVar.i) {
                    int i = rqbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            rqbVar.h(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (rqbVar.m == i3) {
                                rqbVar.m = -1;
                            }
                            rqbVar.A = false;
                            rqbVar.o();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ll7(rqb rqbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = rqbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

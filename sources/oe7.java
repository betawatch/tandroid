// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oe7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ oe7(gj7 gj7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = gj7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zi7 zi7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj;
                xo6 xo6Var = gj7Var.O1;
                HashMap hashMap = gj7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    zi7Var = (zi7) hashMap.get(j2 + "_" + j3);
                } else {
                    zi7Var = (zi7) xo6Var.f(j2);
                }
                if (zi7Var == null) {
                    zi7Var = new zi7();
                    zi7Var.a = j2;
                    zi7Var.b = j3;
                    zi7Var.c = j;
                    zi7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, zi7Var);
                            gj7Var.P1.add(zi7Var);
                        } else {
                            xo6Var.k(j2, zi7Var);
                            gj7Var.N1.add(zi7Var);
                        }
                    }
                }
                zi7Var.e = this.b;
                zi7Var.d = this.d;
                if (z) {
                    gj7Var.P(zi7Var);
                    break;
                }
                break;
            default:
                zfb zfbVar = (zfb) obj;
                if (!zfbVar.i) {
                    int i = zfbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            zfbVar.h(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (zfbVar.m == i3) {
                                zfbVar.m = -1;
                            }
                            zfbVar.A = false;
                            zfbVar.o();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ oe7(zfb zfbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = zfbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

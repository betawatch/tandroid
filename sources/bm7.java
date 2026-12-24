// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bm7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ bm7(pq7 pq7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = pq7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        iq7 iq7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) obj;
                mv6 mv6Var = pq7Var.O1;
                HashMap hashMap = pq7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    iq7Var = (iq7) hashMap.get(j2 + "_" + j3);
                } else {
                    iq7Var = (iq7) mv6Var.f(j2);
                }
                if (iq7Var == null) {
                    iq7Var = new iq7();
                    iq7Var.a = j2;
                    iq7Var.b = j3;
                    iq7Var.c = j;
                    iq7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, iq7Var);
                            pq7Var.P1.add(iq7Var);
                        } else {
                            mv6Var.k(j2, iq7Var);
                            pq7Var.N1.add(iq7Var);
                        }
                    }
                }
                iq7Var.e = this.b;
                iq7Var.d = this.d;
                if (z) {
                    pq7Var.P(iq7Var);
                    break;
                }
                break;
            default:
                qrb qrbVar = (qrb) obj;
                if (!qrbVar.i) {
                    int i = qrbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            qrbVar.h(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (qrbVar.m == i3) {
                                qrbVar.m = -1;
                            }
                            qrbVar.A = false;
                            qrbVar.o();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ bm7(qrb qrbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = qrbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

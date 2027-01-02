// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class c97 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ c97(rd7 rd7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = rd7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jd7 jd7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj;
                xj6 xj6Var = rd7Var.O1;
                HashMap hashMap = rd7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    jd7Var = (jd7) hashMap.get(j2 + "_" + j3);
                } else {
                    jd7Var = (jd7) xj6Var.f(j2);
                }
                if (jd7Var == null) {
                    jd7Var = new jd7();
                    jd7Var.a = j2;
                    jd7Var.b = j3;
                    jd7Var.c = j;
                    jd7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, jd7Var);
                            rd7Var.P1.add(jd7Var);
                        } else {
                            xj6Var.k(j2, jd7Var);
                            rd7Var.N1.add(jd7Var);
                        }
                    }
                }
                jd7Var.e = this.b;
                jd7Var.d = this.d;
                if (z) {
                    rd7Var.P(jd7Var);
                    break;
                }
                break;
            default:
                j5b j5bVar = (j5b) obj;
                if (!j5bVar.i) {
                    int i = j5bVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            j5bVar.j(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (j5bVar.m == i3) {
                                j5bVar.m = -1;
                            }
                            j5bVar.A = false;
                            j5bVar.p();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ c97(j5b j5bVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = j5bVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qfg implements OnCompleteListener {
    public final j35 a;
    public final char b;
    public final vp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public qfg(j35 j35Var, int i, vp vpVar, long j, long j2) {
        this.a = j35Var;
        this.b = i;
        this.c = vpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ms2 a(kfg kfgVar, ai0 ai0Var, int i) {
        zzh zzhVar = ai0Var.B;
        ms2 ms2Var = zzhVar == null ? null : zzhVar.d;
        if (ms2Var != null && ms2Var.b) {
            int[] iArr = ms2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = ms2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (kfgVar.n >= ms2Var.e) {
                    return ms2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (kfgVar.n >= ms2Var.e) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        long j;
        long j2;
        j35 j35Var = this.a;
        if (j35Var.f()) {
            nm9 nm9Var = (nm9) mm9.E1().b;
            if (nm9Var == null || nm9Var.b) {
                kfg kfgVar = (kfg) j35Var.s.get(this.c);
                if (kfgVar != null) {
                    a35 a35Var = kfgVar.b;
                    if (a35Var instanceof ai0) {
                        a35 a35Var2 = a35Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = a35Var2.v;
                        if (nm9Var != null) {
                            z &= nm9Var.c;
                            i = nm9Var.d;
                            i3 = nm9Var.e;
                            i2 = nm9Var.a;
                            if (a35Var2.B != null && !a35Var2.r()) {
                                ms2 a = a(kfgVar, a35Var2, this.b);
                                if (a == null) {
                                    return;
                                }
                                boolean z2 = a.c && j3 > 0;
                                i3 = a.e;
                                z = z2;
                            }
                        } else {
                            i = 5000;
                            i2 = 0;
                            i3 = 100;
                        }
                        int i7 = i;
                        int i8 = -1;
                        if (task.isSuccessful()) {
                            i5 = 0;
                        } else if (task.isCanceled()) {
                            i6 = -1;
                            i5 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof pp) {
                                Status status = ((pp) exception).getStatus();
                                i4 = status.a;
                                ks2 ks2Var = status.d;
                                if (ks2Var != null) {
                                    i5 = i4;
                                    i6 = ks2Var.b;
                                }
                            } else {
                                i4 = 101;
                            }
                            i5 = i4;
                            i6 = -1;
                        }
                        if (z) {
                            long j4 = this.e;
                            long currentTimeMillis = System.currentTimeMillis();
                            i8 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        rfg rfgVar = new rfg(new ah7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        v99 v99Var = j35Var.y;
                        v99Var.sendMessage(v99Var.obtainMessage(18, rfgVar));
                    }
                }
            }
        }
    }
}

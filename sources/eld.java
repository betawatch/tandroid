// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class eld implements OnCompleteListener {
    public final t65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public eld(t65 t65Var, int i, hp hpVar, long j, long j2) {
        this.a = t65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mv2 a(ykd ykdVar, rh0 rh0Var, int i) {
        z5f z5fVar = rh0Var.B;
        mv2 mv2Var = z5fVar == null ? null : z5fVar.d;
        if (mv2Var != null && mv2Var.b) {
            int[] iArr = mv2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = mv2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (ykdVar.n >= mv2Var.e) {
                    return mv2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (ykdVar.n >= mv2Var.e) {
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
        t65 t65Var = this.a;
        if (t65Var.f()) {
            wx9 wx9Var = (wx9) vx9.a0().b;
            if (wx9Var == null || wx9Var.b) {
                ykd ykdVar = (ykd) t65Var.s.get(this.c);
                if (ykdVar != null) {
                    k65 k65Var = ykdVar.b;
                    if (k65Var instanceof rh0) {
                        k65 k65Var2 = k65Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = k65Var2.v;
                        if (wx9Var != null) {
                            z &= wx9Var.c;
                            i = wx9Var.d;
                            i3 = wx9Var.e;
                            i2 = wx9Var.a;
                            if (k65Var2.B != null && !k65Var2.r()) {
                                mv2 a = a(ykdVar, k65Var2, this.b);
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
                            if (exception instanceof bp) {
                                Status status = ((bp) exception).getStatus();
                                i4 = status.a;
                                kv2 kv2Var = status.d;
                                if (kv2Var != null) {
                                    i5 = i4;
                                    i6 = kv2Var.b;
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
                        fld fldVar = new fld(new wn7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        yj9 yj9Var = t65Var.y;
                        yj9Var.sendMessage(yj9Var.obtainMessage(18, fldVar));
                    }
                }
            }
        }
    }
}

// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qhd implements OnCompleteListener {
    public final i65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public qhd(i65 i65Var, int i, hp hpVar, long j, long j2) {
        this.a = i65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ov2 a(khd khdVar, rh0 rh0Var, int i) {
        n2f n2fVar = rh0Var.B;
        ov2 ov2Var = n2fVar == null ? null : n2fVar.d;
        if (ov2Var != null && ov2Var.b) {
            int[] iArr = ov2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = ov2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (khdVar.n >= ov2Var.e) {
                    return ov2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (khdVar.n >= ov2Var.e) {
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
        i65 i65Var = this.a;
        if (i65Var.f()) {
            zv9 zv9Var = (zv9) yv9.z().b;
            if (zv9Var == null || zv9Var.b) {
                khd khdVar = (khd) i65Var.s.get(this.c);
                if (khdVar != null) {
                    y55 y55Var = khdVar.b;
                    if (y55Var instanceof rh0) {
                        y55 y55Var2 = y55Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = y55Var2.v;
                        if (zv9Var != null) {
                            z &= zv9Var.c;
                            i = zv9Var.d;
                            i3 = zv9Var.e;
                            i2 = zv9Var.a;
                            if (y55Var2.B != null && !y55Var2.r()) {
                                ov2 a = a(khdVar, y55Var2, this.b);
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
                                mv2 mv2Var = status.d;
                                if (mv2Var != null) {
                                    i5 = i4;
                                    i6 = mv2Var.b;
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
                        rhd rhdVar = new rhd(new rm7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        ai9 ai9Var = i65Var.y;
                        ai9Var.sendMessage(ai9Var.obtainMessage(18, rhdVar));
                    }
                }
            }
        }
    }
}

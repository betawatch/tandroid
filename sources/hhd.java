// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hhd implements OnCompleteListener {
    public final g65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public hhd(g65 g65Var, int i, hp hpVar, long j, long j2) {
        this.a = g65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ov2 a(bhd bhdVar, rh0 rh0Var, int i) {
        d2f d2fVar = rh0Var.B;
        ov2 ov2Var = d2fVar == null ? null : d2fVar.d;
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
                if (bhdVar.n >= ov2Var.e) {
                    return ov2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (bhdVar.n >= ov2Var.e) {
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
        g65 g65Var = this.a;
        if (g65Var.f()) {
            wv9 wv9Var = (wv9) vv9.z().b;
            if (wv9Var == null || wv9Var.b) {
                bhd bhdVar = (bhd) g65Var.s.get(this.c);
                if (bhdVar != null) {
                    w55 w55Var = bhdVar.b;
                    if (w55Var instanceof rh0) {
                        w55 w55Var2 = w55Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = w55Var2.v;
                        if (wv9Var != null) {
                            z &= wv9Var.c;
                            i = wv9Var.d;
                            i3 = wv9Var.e;
                            i2 = wv9Var.a;
                            if (w55Var2.B != null && !w55Var2.r()) {
                                ov2 a = a(bhdVar, w55Var2, this.b);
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
                        ihd ihdVar = new ihd(new om7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        xh9 xh9Var = g65Var.y;
                        xh9Var.sendMessage(xh9Var.obtainMessage(18, ihdVar));
                    }
                }
            }
        }
    }
}

// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class shd implements OnCompleteListener {
    public final j65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public shd(j65 j65Var, int i, hp hpVar, long j, long j2) {
        this.a = j65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ov2 a(mhd mhdVar, rh0 rh0Var, int i) {
        p2f p2fVar = rh0Var.B;
        ov2 ov2Var = p2fVar == null ? null : p2fVar.d;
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
                if (mhdVar.n >= ov2Var.e) {
                    return ov2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (mhdVar.n >= ov2Var.e) {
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
        j65 j65Var = this.a;
        if (j65Var.f()) {
            aw9 aw9Var = (aw9) zv9.z().b;
            if (aw9Var == null || aw9Var.b) {
                mhd mhdVar = (mhd) j65Var.s.get(this.c);
                if (mhdVar != null) {
                    z55 z55Var = mhdVar.b;
                    if (z55Var instanceof rh0) {
                        z55 z55Var2 = z55Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = z55Var2.v;
                        if (aw9Var != null) {
                            z &= aw9Var.c;
                            i = aw9Var.d;
                            i3 = aw9Var.e;
                            i2 = aw9Var.a;
                            if (z55Var2.B != null && !z55Var2.r()) {
                                ov2 a = a(mhdVar, z55Var2, this.b);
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
                        thd thdVar = new thd(new sm7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        bi9 bi9Var = j65Var.y;
                        bi9Var.sendMessage(bi9Var.obtainMessage(18, thdVar));
                    }
                }
            }
        }
    }
}

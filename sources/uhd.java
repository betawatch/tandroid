// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uhd implements OnCompleteListener {
    public final l65 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public uhd(l65 l65Var, int i, hp hpVar, long j, long j2) {
        this.a = l65Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ov2 a(ohd ohdVar, rh0 rh0Var, int i) {
        r2f r2fVar = rh0Var.B;
        ov2 ov2Var = r2fVar == null ? null : r2fVar.d;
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
                if (ohdVar.n >= ov2Var.e) {
                    return ov2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (ohdVar.n >= ov2Var.e) {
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
        l65 l65Var = this.a;
        if (l65Var.f()) {
            cw9 cw9Var = (cw9) bw9.z().b;
            if (cw9Var == null || cw9Var.b) {
                ohd ohdVar = (ohd) l65Var.s.get(this.c);
                if (ohdVar != null) {
                    b65 b65Var = ohdVar.b;
                    if (b65Var instanceof rh0) {
                        b65 b65Var2 = b65Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = b65Var2.v;
                        if (cw9Var != null) {
                            z &= cw9Var.c;
                            i = cw9Var.d;
                            i3 = cw9Var.e;
                            i2 = cw9Var.a;
                            if (b65Var2.B != null && !b65Var2.r()) {
                                ov2 a = a(ohdVar, b65Var2, this.b);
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
                        vhd vhdVar = new vhd(new um7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        di9 di9Var = l65Var.y;
                        di9Var.sendMessage(di9Var.obtainMessage(18, vhdVar));
                    }
                }
            }
        }
    }
}

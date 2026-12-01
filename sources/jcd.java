// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class jcd implements OnCompleteListener {
    public final d35 a;
    public final char b;
    public final go c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public jcd(d35 d35Var, int i, go goVar, long j, long j2) {
        this.a = d35Var;
        this.b = i;
        this.c = goVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bu2 a(dcd dcdVar, sg0 sg0Var, int i) {
        gxe gxeVar = sg0Var.B;
        bu2 bu2Var = gxeVar == null ? null : gxeVar.d;
        if (bu2Var != null && bu2Var.b) {
            int[] iArr = bu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = bu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (dcdVar.n >= bu2Var.e) {
                    return bu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (dcdVar.n >= bu2Var.e) {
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
        d35 d35Var = this.a;
        if (d35Var.f()) {
            ur9 ur9Var = (ur9) tr9.z().b;
            if (ur9Var == null || ur9Var.b) {
                dcd dcdVar = (dcd) d35Var.s.get(this.c);
                if (dcdVar != null) {
                    t25 t25Var = dcdVar.b;
                    if (t25Var instanceof sg0) {
                        t25 t25Var2 = t25Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = t25Var2.v;
                        if (ur9Var != null) {
                            z &= ur9Var.c;
                            i = ur9Var.d;
                            i3 = ur9Var.e;
                            i2 = ur9Var.a;
                            if (t25Var2.B != null && !t25Var2.r()) {
                                bu2 a = a(dcdVar, t25Var2, this.b);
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
                            if (exception instanceof zn) {
                                Status status = ((zn) exception).getStatus();
                                i4 = status.a;
                                zt2 zt2Var = status.d;
                                if (zt2Var != null) {
                                    i5 = i4;
                                    i6 = zt2Var.b;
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
                        kcd kcdVar = new kcd(new nj7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        ud9 ud9Var = d35Var.y;
                        ud9Var.sendMessage(ud9Var.obtainMessage(18, kcdVar));
                    }
                }
            }
        }
    }
}

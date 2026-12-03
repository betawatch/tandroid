// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class idd implements OnCompleteListener {
    public final w35 a;
    public final char b;
    public final to c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public idd(w35 w35Var, int i, to toVar, long j, long j2) {
        this.a = w35Var;
        this.b = i;
        this.c = toVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tu2 a(cdd cddVar, fh0 fh0Var, int i) {
        eye eyeVar = fh0Var.B;
        tu2 tu2Var = eyeVar == null ? null : eyeVar.d;
        if (tu2Var != null && tu2Var.b) {
            int[] iArr = tu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = tu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (cddVar.n >= tu2Var.e) {
                    return tu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (cddVar.n >= tu2Var.e) {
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
        w35 w35Var = this.a;
        if (w35Var.f()) {
            ls9 ls9Var = (ls9) ks9.D().b;
            if (ls9Var == null || ls9Var.b) {
                cdd cddVar = (cdd) w35Var.s.get(this.c);
                if (cddVar != null) {
                    m35 m35Var = cddVar.b;
                    if (m35Var instanceof fh0) {
                        m35 m35Var2 = m35Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = m35Var2.v;
                        if (ls9Var != null) {
                            z &= ls9Var.c;
                            i = ls9Var.d;
                            i3 = ls9Var.e;
                            i2 = ls9Var.a;
                            if (m35Var2.B != null && !m35Var2.r()) {
                                tu2 a = a(cddVar, m35Var2, this.b);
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
                            if (exception instanceof no) {
                                Status status = ((no) exception).getStatus();
                                i4 = status.a;
                                ru2 ru2Var = status.d;
                                if (ru2Var != null) {
                                    i5 = i4;
                                    i6 = ru2Var.b;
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
                        jdd jddVar = new jdd(new gk7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        ke9 ke9Var = w35Var.y;
                        ke9Var.sendMessage(ke9Var.obtainMessage(18, jddVar));
                    }
                }
            }
        }
    }
}

// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class jdd implements OnCompleteListener {
    public final x35 a;
    public final char b;
    public final to c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public jdd(x35 x35Var, int i, to toVar, long j, long j2) {
        this.a = x35Var;
        this.b = i;
        this.c = toVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static tu2 a(ddd dddVar, fh0 fh0Var, int i) {
        fye fyeVar = fh0Var.B;
        tu2 tu2Var = fyeVar == null ? null : fyeVar.d;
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
                if (dddVar.n >= tu2Var.e) {
                    return tu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (dddVar.n >= tu2Var.e) {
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
        x35 x35Var = this.a;
        if (x35Var.f()) {
            ms9 ms9Var = (ms9) ls9.D().b;
            if (ms9Var == null || ms9Var.b) {
                ddd dddVar = (ddd) x35Var.s.get(this.c);
                if (dddVar != null) {
                    n35 n35Var = dddVar.b;
                    if (n35Var instanceof fh0) {
                        n35 n35Var2 = n35Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = n35Var2.v;
                        if (ms9Var != null) {
                            z &= ms9Var.c;
                            i = ms9Var.d;
                            i3 = ms9Var.e;
                            i2 = ms9Var.a;
                            if (n35Var2.B != null && !n35Var2.r()) {
                                tu2 a = a(dddVar, n35Var2, this.b);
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
                        kdd kddVar = new kdd(new hk7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        le9 le9Var = x35Var.y;
                        le9Var.sendMessage(le9Var.obtainMessage(18, kddVar));
                    }
                }
            }
        }
    }
}

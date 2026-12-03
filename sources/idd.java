// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class idd implements OnCompleteListener {
    public final y35 a;
    public final char b;
    public final uo c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public idd(y35 y35Var, int i, uo uoVar, long j, long j2) {
        this.a = y35Var;
        this.b = i;
        this.c = uoVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uu2 a(cdd cddVar, gh0 gh0Var, int i) {
        eye eyeVar = gh0Var.B;
        uu2 uu2Var = eyeVar == null ? null : eyeVar.d;
        if (uu2Var != null && uu2Var.b) {
            int[] iArr = uu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = uu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (cddVar.n >= uu2Var.e) {
                    return uu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (cddVar.n >= uu2Var.e) {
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
        y35 y35Var = this.a;
        if (y35Var.f()) {
            ms9 ms9Var = (ms9) ls9.D().b;
            if (ms9Var == null || ms9Var.b) {
                cdd cddVar = (cdd) y35Var.s.get(this.c);
                if (cddVar != null) {
                    o35 o35Var = cddVar.b;
                    if (o35Var instanceof gh0) {
                        o35 o35Var2 = o35Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = o35Var2.v;
                        if (ms9Var != null) {
                            z &= ms9Var.c;
                            i = ms9Var.d;
                            i3 = ms9Var.e;
                            i2 = ms9Var.a;
                            if (o35Var2.B != null && !o35Var2.r()) {
                                uu2 a = a(cddVar, o35Var2, this.b);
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
                            if (exception instanceof oo) {
                                Status status = ((oo) exception).getStatus();
                                i4 = status.a;
                                su2 su2Var = status.d;
                                if (su2Var != null) {
                                    i5 = i4;
                                    i6 = su2Var.b;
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
                        jdd jddVar = new jdd(new hk7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        le9 le9Var = y35Var.y;
                        le9Var.sendMessage(le9Var.obtainMessage(18, jddVar));
                    }
                }
            }
        }
    }
}

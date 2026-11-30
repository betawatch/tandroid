// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class o9d implements OnCompleteListener {
    public final k15 a;
    public final char b;
    public final go c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public o9d(k15 k15Var, int i, go goVar, long j, long j2) {
        this.a = k15Var;
        this.b = i;
        this.c = goVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ht2 a(i9d i9dVar, hg0 hg0Var, int i) {
        lue lueVar = hg0Var.B;
        ht2 ht2Var = lueVar == null ? null : lueVar.d;
        if (ht2Var != null && ht2Var.b) {
            int[] iArr = ht2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = ht2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (i9dVar.n >= ht2Var.e) {
                    return ht2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (i9dVar.n >= ht2Var.e) {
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
        k15 k15Var = this.a;
        if (k15Var.f()) {
            lp9 lp9Var = (lp9) kp9.I0().b;
            if (lp9Var == null || lp9Var.b) {
                i9d i9dVar = (i9d) k15Var.s.get(this.c);
                if (i9dVar != null) {
                    a15 a15Var = i9dVar.b;
                    if (a15Var instanceof hg0) {
                        a15 a15Var2 = a15Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = a15Var2.v;
                        if (lp9Var != null) {
                            z &= lp9Var.c;
                            i = lp9Var.d;
                            i3 = lp9Var.e;
                            i2 = lp9Var.a;
                            if (a15Var2.B != null && !a15Var2.r()) {
                                ht2 a = a(i9dVar, a15Var2, this.b);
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
                                ft2 ft2Var = status.d;
                                if (ft2Var != null) {
                                    i5 = i4;
                                    i6 = ft2Var.b;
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
                        p9d p9dVar = new p9d(new jh7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        jb9 jb9Var = k15Var.y;
                        jb9Var.sendMessage(jb9Var.obtainMessage(18, p9dVar));
                    }
                }
            }
        }
    }
}

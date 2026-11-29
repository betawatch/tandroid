// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class aad implements OnCompleteListener {
    public final f25 a;
    public final char b;
    public final hp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public aad(f25 f25Var, int i, hp hpVar, long j, long j2) {
        this.a = f25Var;
        this.b = i;
        this.c = hpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eu2 a(u9d u9dVar, ih0 ih0Var, int i) {
        xue xueVar = ih0Var.B;
        eu2 eu2Var = xueVar == null ? null : xueVar.d;
        if (eu2Var != null && eu2Var.b) {
            int[] iArr = eu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = eu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (u9dVar.n >= eu2Var.e) {
                    return eu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (u9dVar.n >= eu2Var.e) {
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
        f25 f25Var = this.a;
        if (f25Var.f()) {
            up9 up9Var = (up9) tp9.E0().b;
            if (up9Var == null || up9Var.b) {
                u9d u9dVar = (u9d) f25Var.s.get(this.c);
                if (u9dVar != null) {
                    w15 w15Var = u9dVar.b;
                    if (w15Var instanceof ih0) {
                        w15 w15Var2 = w15Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = w15Var2.v;
                        if (up9Var != null) {
                            z &= up9Var.c;
                            i = up9Var.d;
                            i3 = up9Var.e;
                            i2 = up9Var.a;
                            if (w15Var2.B != null && !w15Var2.r()) {
                                eu2 a = a(u9dVar, w15Var2, this.b);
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
                                cu2 cu2Var = status.d;
                                if (cu2Var != null) {
                                    i5 = i4;
                                    i6 = cu2Var.b;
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
                        bad badVar = new bad(new fi7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        tb9 tb9Var = f25Var.y;
                        tb9Var.sendMessage(tb9Var.obtainMessage(18, badVar));
                    }
                }
            }
        }
    }
}

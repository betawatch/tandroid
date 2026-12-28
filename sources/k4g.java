// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k4g implements OnCompleteListener {
    public final z75 a;
    public final char b;
    public final tp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public k4g(z75 z75Var, int i, tp tpVar, long j, long j2) {
        this.a = z75Var;
        this.b = i;
        this.c = tpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xu2 a(e4g e4gVar, hi0 hi0Var, int i) {
        yoh yohVar = hi0Var.B;
        xu2 xu2Var = yohVar == null ? null : yohVar.d;
        if (xu2Var != null && xu2Var.b) {
            int[] iArr = xu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = xu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (e4gVar.n >= xu2Var.e) {
                    return xu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (e4gVar.n >= xu2Var.e) {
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
        z75 z75Var = this.a;
        if (z75Var.f()) {
            zu9 zu9Var = (zu9) yu9.I0().b;
            if (zu9Var == null || zu9Var.b) {
                e4g e4gVar = (e4g) z75Var.s.get(this.c);
                if (e4gVar != null) {
                    p75 p75Var = e4gVar.b;
                    if (p75Var instanceof hi0) {
                        p75 p75Var2 = p75Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = p75Var2.v;
                        if (zu9Var != null) {
                            z &= zu9Var.c;
                            i = zu9Var.d;
                            i3 = zu9Var.e;
                            i2 = zu9Var.a;
                            if (p75Var2.B != null && !p75Var2.r()) {
                                xu2 a = a(e4gVar, p75Var2, this.b);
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
                            if (exception instanceof np) {
                                Status status = ((np) exception).getStatus();
                                i4 = status.a;
                                vu2 vu2Var = status.d;
                                if (vu2Var != null) {
                                    i5 = i4;
                                    i6 = vu2Var.b;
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
                        l4g l4gVar = new l4g(new qm7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        gh9 gh9Var = z75Var.y;
                        gh9Var.sendMessage(gh9Var.obtainMessage(18, l4gVar));
                    }
                }
            }
        }
    }
}

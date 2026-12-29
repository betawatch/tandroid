// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e8g implements OnCompleteListener {
    public final a85 a;
    public final char b;
    public final tp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public e8g(a85 a85Var, int i, tp tpVar, long j, long j2) {
        this.a = a85Var;
        this.b = i;
        this.c = tpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yu2 a(y7g y7gVar, hi0 hi0Var, int i) {
        ssh sshVar = hi0Var.B;
        yu2 yu2Var = sshVar == null ? null : sshVar.d;
        if (yu2Var != null && yu2Var.b) {
            int[] iArr = yu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = yu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (y7gVar.n >= yu2Var.e) {
                    return yu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (y7gVar.n >= yu2Var.e) {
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
        a85 a85Var = this.a;
        if (a85Var.f()) {
            tw9 tw9Var = (tw9) sw9.I0().b;
            if (tw9Var == null || tw9Var.b) {
                y7g y7gVar = (y7g) a85Var.s.get(this.c);
                if (y7gVar != null) {
                    q75 q75Var = y7gVar.b;
                    if (q75Var instanceof hi0) {
                        q75 q75Var2 = q75Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = q75Var2.v;
                        if (tw9Var != null) {
                            z &= tw9Var.c;
                            i = tw9Var.d;
                            i3 = tw9Var.e;
                            i2 = tw9Var.a;
                            if (q75Var2.B != null && !q75Var2.r()) {
                                yu2 a = a(y7gVar, q75Var2, this.b);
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
                                wu2 wu2Var = status.d;
                                if (wu2Var != null) {
                                    i5 = i4;
                                    i6 = wu2Var.b;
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
                        f8g f8gVar = new f8g(new vn7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        yi9 yi9Var = a85Var.y;
                        yi9Var.sendMessage(yi9Var.obtainMessage(18, f8gVar));
                    }
                }
            }
        }
    }
}

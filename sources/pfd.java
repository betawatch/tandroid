// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pfd implements OnCompleteListener {
    public final q55 a;
    public final char b;
    public final gp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public pfd(q55 q55Var, int i, gp gpVar, long j, long j2) {
        this.a = q55Var;
        this.b = i;
        this.c = gpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static cv2 a(jfd jfdVar, rh0 rh0Var, int i) {
        k0f k0fVar = rh0Var.B;
        cv2 cv2Var = k0fVar == null ? null : k0fVar.d;
        if (cv2Var != null && cv2Var.b) {
            int[] iArr = cv2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = cv2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (jfdVar.n >= cv2Var.e) {
                    return cv2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (jfdVar.n >= cv2Var.e) {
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
        q55 q55Var = this.a;
        if (q55Var.f()) {
            pu9 pu9Var = (pu9) ou9.B().b;
            if (pu9Var == null || pu9Var.b) {
                jfd jfdVar = (jfd) q55Var.s.get(this.c);
                if (jfdVar != null) {
                    h55 h55Var = jfdVar.b;
                    if (h55Var instanceof rh0) {
                        h55 h55Var2 = h55Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = h55Var2.v;
                        if (pu9Var != null) {
                            z &= pu9Var.c;
                            i = pu9Var.d;
                            i3 = pu9Var.e;
                            i2 = pu9Var.a;
                            if (h55Var2.B != null && !h55Var2.r()) {
                                cv2 a = a(jfdVar, h55Var2, this.b);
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
                            if (exception instanceof ap) {
                                Status status = ((ap) exception).getStatus();
                                i4 = status.a;
                                av2 av2Var = status.d;
                                if (av2Var != null) {
                                    i5 = i4;
                                    i6 = av2Var.b;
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
                        qfd qfdVar = new qfd(new rl7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        vg9 vg9Var = q55Var.y;
                        vg9Var.sendMessage(vg9Var.obtainMessage(18, qfdVar));
                    }
                }
            }
        }
    }
}

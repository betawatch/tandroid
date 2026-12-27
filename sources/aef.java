// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class aef implements OnCompleteListener {
    public final bc5 a;
    public final char b;
    public final gq c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public aef(bc5 bc5Var, int i, gq gqVar, long j, long j2) {
        this.a = bc5Var;
        this.b = i;
        this.c = gqVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static px2 a(udf udfVar, aj0 aj0Var, int i) {
        ryg rygVar = aj0Var.B;
        px2 px2Var = rygVar == null ? null : rygVar.d;
        if (px2Var != null && px2Var.b) {
            int[] iArr = px2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = px2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (udfVar.n >= px2Var.e) {
                    return px2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (udfVar.n >= px2Var.e) {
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
        bc5 bc5Var = this.a;
        if (bc5Var.f()) {
            h4a h4aVar = (h4a) g4a.C().b;
            if (h4aVar == null || h4aVar.b) {
                udf udfVar = (udf) bc5Var.s.get(this.c);
                if (udfVar != null) {
                    sb5 sb5Var = udfVar.b;
                    if (sb5Var instanceof aj0) {
                        sb5 sb5Var2 = sb5Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = sb5Var2.v;
                        if (h4aVar != null) {
                            z &= h4aVar.c;
                            i = h4aVar.d;
                            i3 = h4aVar.e;
                            i2 = h4aVar.a;
                            if (sb5Var2.B != null && !sb5Var2.r()) {
                                px2 a = a(udfVar, sb5Var2, this.b);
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
                            if (exception instanceof aq) {
                                Status status = ((aq) exception).getStatus();
                                i4 = status.a;
                                nx2 nx2Var = status.d;
                                if (nx2Var != null) {
                                    i5 = i4;
                                    i6 = nx2Var.b;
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
                        bef befVar = new bef(new tt7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        lq9 lq9Var = bc5Var.y;
                        lq9Var.sendMessage(lq9Var.obtainMessage(18, befVar));
                    }
                }
            }
        }
    }
}

// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class hsd implements OnCompleteListener {
    public final za5 a;
    public final char b;
    public final ip c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public hsd(za5 za5Var, int i, ip ipVar, long j, long j2) {
        this.a = za5Var;
        this.b = i;
        this.c = ipVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static uw2 a(bsd bsdVar, di0 di0Var, int i) {
        ycf ycfVar = di0Var.B;
        uw2 uw2Var = ycfVar == null ? null : ycfVar.d;
        if (uw2Var != null && uw2Var.b) {
            int[] iArr = uw2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = uw2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (bsdVar.n >= uw2Var.e) {
                    return uw2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (bsdVar.n >= uw2Var.e) {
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
        za5 za5Var = this.a;
        if (za5Var.f()) {
            z2a z2aVar = (z2a) y2a.V().b;
            if (z2aVar == null || z2aVar.b) {
                bsd bsdVar = (bsd) za5Var.s.get(this.c);
                if (bsdVar != null) {
                    oa5 oa5Var = bsdVar.b;
                    if (oa5Var instanceof di0) {
                        oa5 oa5Var2 = oa5Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = oa5Var2.v;
                        if (z2aVar != null) {
                            z &= z2aVar.c;
                            i = z2aVar.d;
                            i3 = z2aVar.e;
                            i2 = z2aVar.a;
                            if (oa5Var2.B != null && !oa5Var2.r()) {
                                uw2 a = a(bsdVar, oa5Var2, this.b);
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
                            if (exception instanceof cp) {
                                Status status = ((cp) exception).getStatus();
                                i4 = status.a;
                                sw2 sw2Var = status.d;
                                if (sw2Var != null) {
                                    i5 = i4;
                                    i6 = sw2Var.b;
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
                        isd isdVar = new isd(new ls7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        yo9 yo9Var = za5Var.y;
                        yo9Var.sendMessage(yo9Var.obtainMessage(18, isdVar));
                    }
                }
            }
        }
    }
}

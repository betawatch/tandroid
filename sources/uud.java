// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class uud implements OnCompleteListener {
    public final hc5 a;
    public final char b;
    public final iq c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public uud(hc5 hc5Var, int i, iq iqVar, long j, long j2) {
        this.a = hc5Var;
        this.b = i;
        this.c = iqVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static xx2 a(oud oudVar, dj0 dj0Var, int i) {
        lff lffVar = dj0Var.B;
        xx2 xx2Var = lffVar == null ? null : lffVar.d;
        if (xx2Var != null && xx2Var.b) {
            int[] iArr = xx2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = xx2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (oudVar.n >= xx2Var.e) {
                    return xx2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (oudVar.n >= xx2Var.e) {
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
        hc5 hc5Var = this.a;
        if (hc5Var.f()) {
            o4a o4aVar = (o4a) n4a.V().b;
            if (o4aVar == null || o4aVar.b) {
                oud oudVar = (oud) hc5Var.s.get(this.c);
                if (oudVar != null) {
                    yb5 yb5Var = oudVar.b;
                    if (yb5Var instanceof dj0) {
                        yb5 yb5Var2 = yb5Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = yb5Var2.v;
                        if (o4aVar != null) {
                            z &= o4aVar.c;
                            i = o4aVar.d;
                            i3 = o4aVar.e;
                            i2 = o4aVar.a;
                            if (yb5Var2.B != null && !yb5Var2.r()) {
                                xx2 a = a(oudVar, yb5Var2, this.b);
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
                            if (exception instanceof cq) {
                                Status status = ((cq) exception).getStatus();
                                i4 = status.a;
                                vx2 vx2Var = status.d;
                                if (vx2Var != null) {
                                    i5 = i4;
                                    i6 = vx2Var.b;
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
                        vud vudVar = new vud(new xt7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        rq9 rq9Var = hc5Var.y;
                        rq9Var.sendMessage(rq9Var.obtainMessage(18, vudVar));
                    }
                }
            }
        }
    }
}

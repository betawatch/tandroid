// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ltd implements OnCompleteListener {
    public final ec5 a;
    public final char b;
    public final iq c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public ltd(ec5 ec5Var, int i, iq iqVar, long j, long j2) {
        this.a = ec5Var;
        this.b = i;
        this.c = iqVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static vx2 a(ftd ftdVar, dj0 dj0Var, int i) {
        cef cefVar = dj0Var.B;
        vx2 vx2Var = cefVar == null ? null : cefVar.d;
        if (vx2Var != null && vx2Var.b) {
            int[] iArr = vx2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = vx2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (ftdVar.n >= vx2Var.e) {
                    return vx2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (ftdVar.n >= vx2Var.e) {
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
        ec5 ec5Var = this.a;
        if (ec5Var.f()) {
            n3a n3aVar = (n3a) m3a.V().b;
            if (n3aVar == null || n3aVar.b) {
                ftd ftdVar = (ftd) ec5Var.s.get(this.c);
                if (ftdVar != null) {
                    vb5 vb5Var = ftdVar.b;
                    if (vb5Var instanceof dj0) {
                        vb5 vb5Var2 = vb5Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = vb5Var2.v;
                        if (n3aVar != null) {
                            z &= n3aVar.c;
                            i = n3aVar.d;
                            i3 = n3aVar.e;
                            i2 = n3aVar.a;
                            if (vb5Var2.B != null && !vb5Var2.r()) {
                                vx2 a = a(ftdVar, vb5Var2, this.b);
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
                                tx2 tx2Var = status.d;
                                if (tx2Var != null) {
                                    i5 = i4;
                                    i6 = tx2Var.b;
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
                        mtd mtdVar = new mtd(new jt7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        rp9 rp9Var = ec5Var.y;
                        rp9Var.sendMessage(rp9Var.obtainMessage(18, mtdVar));
                    }
                }
            }
        }
    }
}

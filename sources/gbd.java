// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gbd implements OnCompleteListener {
    public final e25 a;
    public final char b;
    public final ho c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public gbd(e25 e25Var, int i, ho hoVar, long j, long j2) {
        this.a = e25Var;
        this.b = i;
        this.c = hoVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static it2 a(abd abdVar, hg0 hg0Var, int i) {
        ewe eweVar = hg0Var.B;
        it2 it2Var = eweVar == null ? null : eweVar.d;
        if (it2Var != null && it2Var.b) {
            int[] iArr = it2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = it2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (abdVar.n >= it2Var.e) {
                    return it2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (abdVar.n >= it2Var.e) {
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
        e25 e25Var = this.a;
        if (e25Var.f()) {
            sq9 sq9Var = (sq9) rq9.E0().b;
            if (sq9Var == null || sq9Var.b) {
                abd abdVar = (abd) e25Var.s.get(this.c);
                if (abdVar != null) {
                    v15 v15Var = abdVar.b;
                    if (v15Var instanceof hg0) {
                        v15 v15Var2 = v15Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = v15Var2.v;
                        if (sq9Var != null) {
                            z &= sq9Var.c;
                            i = sq9Var.d;
                            i3 = sq9Var.e;
                            i2 = sq9Var.a;
                            if (v15Var2.B != null && !v15Var2.r()) {
                                it2 a = a(abdVar, v15Var2, this.b);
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
                            if (exception instanceof ao) {
                                Status status = ((ao) exception).getStatus();
                                i4 = status.a;
                                gt2 gt2Var = status.d;
                                if (gt2Var != null) {
                                    i5 = i4;
                                    i6 = gt2Var.b;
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
                        hbd hbdVar = new hbd(new mi7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        qc9 qc9Var = e25Var.y;
                        qc9Var.sendMessage(qc9Var.obtainMessage(18, hbdVar));
                    }
                }
            }
        }
    }
}

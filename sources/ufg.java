// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ufg implements OnCompleteListener {
    public final f55 a;
    public final char b;
    public final vp c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public ufg(f55 f55Var, int i, vp vpVar, long j, long j2) {
        this.a = f55Var;
        this.b = i;
        this.c = vpVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static it2 a(ofg ofgVar, bi0 bi0Var, int i) {
        g0i g0iVar = bi0Var.B;
        it2 it2Var = g0iVar == null ? null : g0iVar.d;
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
                if (ofgVar.n >= it2Var.e) {
                    return it2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (ofgVar.n >= it2Var.e) {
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
        f55 f55Var = this.a;
        if (f55Var.f()) {
            uq9 uq9Var = (uq9) tq9.g0().b;
            if (uq9Var == null || uq9Var.b) {
                ofg ofgVar = (ofg) f55Var.s.get(this.c);
                if (ofgVar != null) {
                    w45 w45Var = ofgVar.b;
                    if (w45Var instanceof bi0) {
                        w45 w45Var2 = w45Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = w45Var2.v;
                        if (uq9Var != null) {
                            z &= uq9Var.c;
                            i = uq9Var.d;
                            i3 = uq9Var.e;
                            i2 = uq9Var.a;
                            if (w45Var2.B != null && !w45Var2.r()) {
                                it2 a = a(ofgVar, w45Var2, this.b);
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
                            if (exception instanceof pp) {
                                Status status = ((pp) exception).getStatus();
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
                        vfg vfgVar = new vfg(new pj7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        od9 od9Var = f55Var.y;
                        od9Var.sendMessage(od9Var.obtainMessage(18, vfgVar));
                    }
                }
            }
        }
    }
}

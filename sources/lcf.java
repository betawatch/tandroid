// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lcf implements OnCompleteListener {
    public final ac5 a;
    public final char b;
    public final gq c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public lcf(ac5 ac5Var, int i, gq gqVar, long j, long j2) {
        this.a = ac5Var;
        this.b = i;
        this.c = gqVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ox2 a(fcf fcfVar, aj0 aj0Var, int i) {
        cxg cxgVar = aj0Var.B;
        ox2 ox2Var = cxgVar == null ? null : cxgVar.d;
        if (ox2Var != null && ox2Var.b) {
            int[] iArr = ox2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = ox2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (fcfVar.n >= ox2Var.e) {
                    return ox2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (fcfVar.n >= ox2Var.e) {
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
        ac5 ac5Var = this.a;
        if (ac5Var.f()) {
            i3a i3aVar = (i3a) h3a.C().b;
            if (i3aVar == null || i3aVar.b) {
                fcf fcfVar = (fcf) ac5Var.s.get(this.c);
                if (fcfVar != null) {
                    rb5 rb5Var = fcfVar.b;
                    if (rb5Var instanceof aj0) {
                        rb5 rb5Var2 = rb5Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = rb5Var2.v;
                        if (i3aVar != null) {
                            z &= i3aVar.c;
                            i = i3aVar.d;
                            i3 = i3aVar.e;
                            i2 = i3aVar.a;
                            if (rb5Var2.B != null && !rb5Var2.r()) {
                                ox2 a = a(fcfVar, rb5Var2, this.b);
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
                                mx2 mx2Var = status.d;
                                if (mx2Var != null) {
                                    i5 = i4;
                                    i6 = mx2Var.b;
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
                        mcf mcfVar = new mcf(new ft7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        mp9 mp9Var = ac5Var.y;
                        mp9Var.sendMessage(mp9Var.obtainMessage(18, mcfVar));
                    }
                }
            }
        }
    }
}

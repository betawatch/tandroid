// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dfd implements OnCompleteListener {
    public final m45 a;
    public final char b;
    public final zo c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public dfd(m45 m45Var, int i, zo zoVar, long j, long j2) {
        this.a = m45Var;
        this.b = i;
        this.c = zoVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yu2 a(xed xedVar, kh0 kh0Var, int i) {
        zze zzeVar = kh0Var.B;
        yu2 yu2Var = zzeVar == null ? null : zzeVar.d;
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
                if (xedVar.n >= yu2Var.e) {
                    return yu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (xedVar.n >= yu2Var.e) {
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
        m45 m45Var = this.a;
        if (m45Var.f()) {
            cu9 cu9Var = (cu9) bu9.m().b;
            if (cu9Var == null || cu9Var.b) {
                xed xedVar = (xed) m45Var.s.get(this.c);
                if (xedVar != null) {
                    c45 c45Var = xedVar.b;
                    if (c45Var instanceof kh0) {
                        c45 c45Var2 = c45Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = c45Var2.v;
                        if (cu9Var != null) {
                            z &= cu9Var.c;
                            i = cu9Var.d;
                            i3 = cu9Var.e;
                            i2 = cu9Var.a;
                            if (c45Var2.B != null && !c45Var2.r()) {
                                yu2 a = a(xedVar, c45Var2, this.b);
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
                            if (exception instanceof to) {
                                Status status = ((to) exception).getStatus();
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
                        efd efdVar = new efd(new yk7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        ag9 ag9Var = m45Var.y;
                        ag9Var.sendMessage(ag9Var.obtainMessage(18, efdVar));
                    }
                }
            }
        }
    }
}

// default package

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class kcd implements OnCompleteListener {
    public final c35 a;
    public final char b;
    public final go c;
    public final long d;
    public final long e;

    /* JADX WARN: Multi-variable type inference failed */
    public kcd(c35 c35Var, int i, go goVar, long j, long j2) {
        this.a = c35Var;
        this.b = i;
        this.c = goVar;
        this.d = j;
        this.e = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static bu2 a(ecd ecdVar, sg0 sg0Var, int i) {
        hxe hxeVar = sg0Var.B;
        bu2 bu2Var = hxeVar == null ? null : hxeVar.d;
        if (bu2Var != null && bu2Var.b) {
            int[] iArr = bu2Var.d;
            int i2 = 0;
            if (iArr == null) {
                int[] iArr2 = bu2Var.f;
                if (iArr2 != null) {
                    while (i2 < iArr2.length) {
                        if (iArr2[i2] == i) {
                            break;
                        }
                        i2++;
                    }
                }
                if (ecdVar.n >= bu2Var.e) {
                    return bu2Var;
                }
            } else {
                while (i2 < iArr.length) {
                    if (iArr[i2] != i) {
                        i2++;
                    } else if (ecdVar.n >= bu2Var.e) {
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
        c35 c35Var = this.a;
        if (c35Var.f()) {
            wr9 wr9Var = (wr9) vr9.z().b;
            if (wr9Var == null || wr9Var.b) {
                ecd ecdVar = (ecd) c35Var.s.get(this.c);
                if (ecdVar != null) {
                    s25 s25Var = ecdVar.b;
                    if (s25Var instanceof sg0) {
                        s25 s25Var2 = s25Var;
                        long j3 = this.d;
                        int i6 = 0;
                        boolean z = j3 > 0;
                        short s = s25Var2.v;
                        if (wr9Var != null) {
                            z &= wr9Var.c;
                            i = wr9Var.d;
                            i3 = wr9Var.e;
                            i2 = wr9Var.a;
                            if (s25Var2.B != null && !s25Var2.r()) {
                                bu2 a = a(ecdVar, s25Var2, this.b);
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
                            if (exception instanceof zn) {
                                Status status = ((zn) exception).getStatus();
                                i4 = status.a;
                                zt2 zt2Var = status.d;
                                if (zt2Var != null) {
                                    i5 = i4;
                                    i6 = zt2Var.b;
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
                        lcd lcdVar = new lcd(new nj7(this.b, i5, i6, j, j2, null, null, s, i8), i2, i7, i3);
                        vd9 vd9Var = c35Var.y;
                        vd9Var.sendMessage(vd9Var.obtainMessage(18, lcdVar));
                    }
                }
            }
        }
    }
}

// default package

import android.os.SystemClock;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ bx5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fy9 fy9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                fy9 fy9Var2 = rVar.S;
                if (fy9Var2 != null && fy9Var2.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = rVar.I0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        rVar.B();
                        break;
                    }
                }
                break;
            case 1:
                int i = r.N0;
                rVar.k();
                break;
            default:
                int i2 = r.N0;
                gy9 gy9Var = rVar.Q;
                if (gy9Var != null && (fy9Var = rVar.S) != null) {
                    if (fy9Var.a != 3) {
                        if (fy9Var.e) {
                            gy9Var.p();
                            break;
                        }
                    } else {
                        rVar.r();
                        break;
                    }
                }
                break;
        }
    }
}

// default package

import android.os.SystemClock;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ lu5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ru9 ru9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                ru9 ru9Var2 = rVar.S;
                if (ru9Var2 != null && ru9Var2.a == 3) {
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
                su9 su9Var = rVar.Q;
                if (su9Var != null && (ru9Var = rVar.S) != null) {
                    if (ru9Var.a != 3) {
                        if (ru9Var.e) {
                            su9Var.p();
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

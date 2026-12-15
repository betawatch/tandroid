// default package

import android.os.SystemClock;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dx5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ dx5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hy9 hy9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                hy9 hy9Var2 = rVar.S;
                if (hy9Var2 != null && hy9Var2.a == 3) {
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
                iy9 iy9Var = rVar.Q;
                if (iy9Var != null && (hy9Var = rVar.S) != null) {
                    if (hy9Var.a != 3) {
                        if (hy9Var.e) {
                            iy9Var.p();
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

// default package

import android.os.SystemClock;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r b;

    public /* synthetic */ rt5(r rVar, byte b) {
        this.a = b;
        this.b = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cu9 cu9Var;
        byte b = this.a;
        r rVar = this.b;
        switch (b) {
            case 0:
                cu9 cu9Var2 = rVar.S;
                if (cu9Var2 != null && cu9Var2.a == 3) {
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
                du9 du9Var = rVar.Q;
                if (du9Var != null && (cu9Var = rVar.S) != null) {
                    if (cu9Var.a != 3) {
                        if (cu9Var.e) {
                            du9Var.p();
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

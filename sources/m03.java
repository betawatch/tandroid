// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m03 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((z42) this.c).h).cancel();
                    ((z42) this.c).h = null;
                } catch (Exception e) {
                    lf4.g(e, true);
                }
                Utilities.g.b(new gx2((z42) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                rx5 rx5Var = (rx5) this.c;
                try {
                    rx5Var.f.cancel();
                    rx5Var.f = null;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                }
                am.f3(new qx5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).r1) {
                    am.f3(new jn6((Object) this, this.b, (byte) 8));
                }
                return;
            default:
                z2a z2aVar = (z2a) this.c;
                try {
                    z2aVar.n.cancel();
                    z2aVar.n = null;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                }
                String str = (String) this.b;
                z2aVar.getClass();
                am.f3(new nx9((Object) z2aVar, (Object) str, (byte) 5));
                return;
        }
    }
}

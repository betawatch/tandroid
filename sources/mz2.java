// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mz2 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((h42) this.c).h).cancel();
                    ((h42) this.c).h = null;
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                Utilities.g.c(new fw2((h42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                gv5 gv5Var = (gv5) this.c;
                try {
                    gv5Var.f.cancel();
                    gv5Var.f = null;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
                gl.d3(new fv5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    gl.d3(new tq6((Object) this, this.b, (byte) 3));
                }
                return;
            default:
                e0a e0aVar = (e0a) this.c;
                try {
                    e0aVar.n.cancel();
                    e0aVar.n = null;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                }
                String str = (String) this.b;
                e0aVar.getClass();
                gl.d3(new iq9(e0aVar, str, (byte) 16));
                return;
        }
    }
}

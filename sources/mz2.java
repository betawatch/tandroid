// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
                    zd4.g(e, true);
                }
                Utilities.g.c(new fw2((h42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                fv5 fv5Var = (fv5) this.c;
                try {
                    fv5Var.f.cancel();
                    fv5Var.f = null;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                }
                gl.d3(new ev5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    gl.d3(new sq6((Object) this, this.b, (byte) 3));
                }
                return;
            default:
                f0a f0aVar = (f0a) this.c;
                try {
                    f0aVar.n.cancel();
                    f0aVar.n = null;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                String str = (String) this.b;
                f0aVar.getClass();
                gl.d3(new ko9(f0aVar, str, (byte) 17));
                return;
        }
    }
}

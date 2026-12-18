// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class e23 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e23(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((b62) this.c).h).cancel();
                    ((b62) this.c).h = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                Utilities.g.b(new xy2((b62) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                v36 v36Var = (v36) this.c;
                try {
                    v36Var.f.cancel();
                    v36Var.f = null;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                cm.f3(new u36(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    cm.f3(new ps6((Object) this, this.b, (byte) 16));
                }
                return;
            default:
                bca bcaVar = (bca) this.c;
                try {
                    bcaVar.n.cancel();
                    bcaVar.n = null;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                String str = (String) this.b;
                bcaVar.getClass();
                cm.f3(new ay9(bcaVar, str, (byte) 19));
                return;
        }
    }
}

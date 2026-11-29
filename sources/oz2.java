// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oz2 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oz2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        byte b = 4;
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((n42) this.c).h).cancel();
                    ((n42) this.c).h = null;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                Utilities.g.c(new hw2((n42) this.c, (String) this.b, (byte) 4));
                return;
            case 1:
                zt5 zt5Var = (zt5) this.c;
                try {
                    zt5Var.f.cancel();
                    zt5Var.f = null;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                hm.c3(new yt5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    hm.c3(new mp6(this, (s67) this.b, b));
                }
                return;
            default:
                dy9 dy9Var = (dy9) this.c;
                try {
                    dy9Var.n.cancel();
                    dy9Var.n = null;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                String str = (String) this.b;
                dy9Var.getClass();
                hm.c3(new op9(dy9Var, str, (byte) 13));
                return;
        }
    }
}

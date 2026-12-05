// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f03 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((u42) this.c).h).cancel();
                    ((u42) this.c).h = null;
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                Utilities.g.b(new yw2((u42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                jw5 jw5Var = (jw5) this.c;
                try {
                    jw5Var.f.cancel();
                    jw5Var.f = null;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
                pl.e3(new iw5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    pl.e3(new kq6((Object) this, this.b, (byte) 5));
                }
                return;
            default:
                ew2 ew2Var = (ew2) this.c;
                try {
                    ew2Var.n.cancel();
                    ew2Var.n = null;
                } catch (Exception e3) {
                    ef4.g(e3, true);
                }
                String str = (String) this.b;
                ew2Var.getClass();
                pl.e3(new hi9(ew2Var, str, (byte) 27));
                return;
        }
    }
}

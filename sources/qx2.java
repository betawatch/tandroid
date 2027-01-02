// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qx2 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qx2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((d32) this.c).h).cancel();
                    ((d32) this.c).h = null;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                Utilities.g.b(new mu2(this.c, this.b, (byte) 3));
                return;
            case 1:
                c40 c40Var = (c40) this.c;
                try {
                    ((Timer) c40Var.n).cancel();
                    c40Var.n = null;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
                pm.h3(new wt5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    pm.h3(new hh6((Object) this, this.b, (byte) 20));
                }
                return;
            default:
                ut2 ut2Var = (ut2) this.c;
                try {
                    ut2Var.n.cancel();
                    ut2Var.n = null;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                }
                String str = (String) this.b;
                ut2Var.getClass();
                pm.h3(new hf9(ut2Var, str, (byte) 23));
                return;
        }
    }
}

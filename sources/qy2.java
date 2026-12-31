// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qy2 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qy2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((q32) this.c).h).cancel();
                    ((q32) this.c).h = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                Utilities.g.b(new kv2((q32) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                xv5 xv5Var = (xv5) this.c;
                try {
                    xv5Var.f.cancel();
                    xv5Var.f = null;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                pm.h3(new wv5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    pm.h3(new mj6((Object) this, this.b, (byte) 20));
                }
                return;
            default:
                lz9 lz9Var = (lz9) this.c;
                try {
                    lz9Var.n.cancel();
                    lz9Var.n = null;
                } catch (Exception e3) {
                    qe4.g(e3, true);
                }
                String str = (String) this.b;
                lz9Var.getClass();
                pm.h3(new cj9(lz9Var, str, (byte) 23));
                return;
        }
    }
}

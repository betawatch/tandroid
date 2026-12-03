// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g03 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((v42) this.c).h).cancel();
                    ((v42) this.c).h = null;
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                Utilities.g.b(new zw2((v42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                bw5 bw5Var = (bw5) this.c;
                try {
                    bw5Var.f.cancel();
                    bw5Var.f = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                pl.e3(new aw5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    pl.e3(new nr6((Object) this, this.b, (byte) 3));
                }
                return;
            default:
                fw2 fw2Var = (fw2) this.c;
                try {
                    fw2Var.n.cancel();
                    fw2Var.n = null;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                String str = (String) this.b;
                fw2Var.getClass();
                pl.e3(new zo9(fw2Var, str, (byte) 17));
                return;
        }
    }
}

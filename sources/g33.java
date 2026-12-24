// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g33 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((y62) this.c).h).cancel();
                    ((y62) this.c).h = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                Utilities.g.b(new a03((y62) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                d56 d56Var = (d56) this.c;
                try {
                    d56Var.f.cancel();
                    d56Var.f = null;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                cn.g3(new c56(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).u1) {
                    cn.g3(new kt6((Object) this, this.b, (byte) 18));
                }
                return;
            default:
                gz2 gz2Var = (gz2) this.c;
                try {
                    gz2Var.n.cancel();
                    gz2Var.n = null;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                String str = (String) this.b;
                gz2Var.getClass();
                cn.g3(new hw9(gz2Var, str, (byte) 23));
                return;
        }
    }
}

// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    ve4.g(e, true);
                }
                Utilities.g.c(new yw2((u42) this.c, (String) this.b, (byte) 2));
                return;
            case 1:
                aw5 aw5Var = (aw5) this.c;
                try {
                    aw5Var.f.cancel();
                    aw5Var.f = null;
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                ol.d3(new zv5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    ol.d3(new mr6((Object) this, this.b, (byte) 3));
                }
                return;
            default:
                v0a v0aVar = (v0a) this.c;
                try {
                    v0aVar.n.cancel();
                    v0aVar.n = null;
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                String str = (String) this.b;
                v0aVar.getClass();
                ol.d3(new ap9(v0aVar, str, (byte) 17));
                return;
        }
    }
}

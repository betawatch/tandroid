// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ry2 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ry2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        byte b = 3;
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((r32) this.c).h).cancel();
                    ((r32) this.c).h = null;
                } catch (Exception e) {
                    yc4.g(e, true);
                }
                Utilities.g.c(new kv2((r32) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                et5 et5Var = (et5) this.c;
                try {
                    et5Var.f.cancel();
                    et5Var.f = null;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                }
                gl.d3(new dt5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    gl.d3(new ro6(this, (y57) this.b, b));
                }
                return;
            default:
                vx9 vx9Var = (vx9) this.c;
                try {
                    vx9Var.n.cancel();
                    vx9Var.n = null;
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                String str = (String) this.b;
                vx9Var.getClass();
                gl.d3(new ep9(vx9Var, str, (byte) 15));
                return;
        }
    }
}

// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ty2 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ty2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((r32) this.c).h).cancel();
                    ((r32) this.c).h = null;
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                Utilities.g.c(new mv2((r32) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                hu5 hu5Var = (hu5) this.c;
                try {
                    hu5Var.f.cancel();
                    hu5Var.f = null;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                hl.d3(new gu5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    hl.d3(new vp6((Object) this, this.b, (byte) 4));
                }
                return;
            default:
                cz9 cz9Var = (cz9) this.c;
                try {
                    cz9Var.n.cancel();
                    cz9Var.n = null;
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                String str = (String) this.b;
                cz9Var.getClass();
                hl.d3(new fp9(cz9Var, str, (byte) 16));
                return;
        }
    }
}

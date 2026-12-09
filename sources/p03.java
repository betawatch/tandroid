// default package

import java.util.Timer;
import java.util.TimerTask;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p03 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p03(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                try {
                    ((Timer) ((d52) this.c).h).cancel();
                    ((d52) this.c).h = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                Utilities.g.b(new ix2((d52) this.c, (String) this.b, (byte) 3));
                return;
            case 1:
                tx5 tx5Var = (tx5) this.c;
                try {
                    tx5Var.f.cancel();
                    tx5Var.f = null;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                bm.f3(new sx5(this, (String) this.b, (byte) 0));
                return;
            case 2:
                synchronized (((MediaController) this.c).x1) {
                    bm.f3(new qn6((Object) this, this.b, (byte) 8));
                }
                return;
            default:
                i3a i3aVar = (i3a) this.c;
                try {
                    i3aVar.n.cancel();
                    i3aVar.n = null;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                String str = (String) this.b;
                i3aVar.getClass();
                bm.f3(new wx9((Object) i3aVar, (Object) str, (byte) 5));
                return;
        }
    }
}

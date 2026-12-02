// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class i55 implements Runnable, kr7 {
    public boolean a;
    public final /* synthetic */ or7 b;
    public final /* synthetic */ c96 c;
    public final /* synthetic */ c d;

    public i55(or7 or7Var, c96 c96Var, c cVar) {
        this.b = or7Var;
        this.c = c96Var;
        this.d = cVar;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.d;
        if (cVar.e != null) {
            ArrayList arrayList = cVar.J;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((q55) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.c4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        gl.r(this);
        this.b.n(this, or7.c4);
        this.c.run();
    }
}

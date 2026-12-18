// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gd5 implements Runnable, r18 {
    public boolean a;
    public final /* synthetic */ v18 b;
    public final /* synthetic */ ps6 c;
    public final /* synthetic */ c d;

    public gd5(v18 v18Var, ps6 ps6Var, c cVar) {
        this.b = v18Var;
        this.c = ps6Var;
        this.d = cVar;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.d;
        if (cVar.e != null) {
            ArrayList arrayList = cVar.K;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((od5) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.e4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        cm.r(this);
        this.b.n(this, v18.e4);
        this.c.run();
    }
}

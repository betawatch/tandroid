// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class c65 implements Runnable, zr7 {
    public boolean a;
    public final /* synthetic */ ds7 b;
    public final /* synthetic */ w96 c;
    public final /* synthetic */ c d;

    public c65(ds7 ds7Var, w96 w96Var, c cVar) {
        this.b = ds7Var;
        this.c = w96Var;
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
                if (((k65) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.c4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        ol.r(this);
        this.b.n(this, ds7.c4);
        this.c.run();
    }
}

// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class e65 implements Runnable, as7 {
    public boolean a;
    public final /* synthetic */ es7 b;
    public final /* synthetic */ y96 c;
    public final /* synthetic */ c d;

    public e65(es7 es7Var, y96 y96Var, c cVar) {
        this.b = es7Var;
        this.c = y96Var;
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
                if (((m65) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.c4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        pl.r(this);
        this.b.n(this, es7.c4);
        this.c.run();
    }
}

// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l45 implements Runnable, hq7 {
    public boolean a;
    public final /* synthetic */ lq7 b;
    public final /* synthetic */ f66 c;
    public final /* synthetic */ c d;

    public l45(lq7 lq7Var, f66 f66Var, c cVar) {
        this.b = lq7Var;
        this.c = f66Var;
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
                if (((t45) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.c4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        hl.r(this);
        this.b.n(this, lq7.c4);
        this.c.run();
    }
}

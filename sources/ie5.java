// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ie5 implements Runnable, a38 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ e38 d;
    public final /* synthetic */ dt6 e;
    public final /* synthetic */ c f;
    public final /* synthetic */ int h;

    public ie5(e38 e38Var, dt6 dt6Var, c cVar, int i) {
        this.d = e38Var;
        this.e = dt6Var;
        this.f = cVar;
        this.h = i;
    }

    public final void a() {
        if (this.a) {
            return;
        }
        c cVar = this.f;
        if (cVar.e != null) {
            int i = 0;
            if (!this.b) {
                this.b = true;
                df5 e = df5.e(this.h);
                lb5 lb5Var = new lb5(this, (byte) 4);
                e.k(false);
                if (e.e < 0) {
                    lb5Var.run();
                } else {
                    e.v.add(lb5Var);
                }
            }
            if (this.a || !this.c) {
                return;
            }
            ArrayList arrayList = cVar.K;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((qe5) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.i4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        an.r(this);
        this.d.n(this, e38.i4);
        this.e.run();
    }
}

// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pe5 implements Runnable, f38 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ j38 d;
    public final /* synthetic */ kt6 e;
    public final /* synthetic */ c f;
    public final /* synthetic */ int h;

    public pe5(j38 j38Var, kt6 kt6Var, c cVar, int i) {
        this.d = j38Var;
        this.e = kt6Var;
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
                lf5 e = lf5.e(this.h);
                rb5 rb5Var = new rb5(this, (byte) 4);
                e.j(false);
                if (e.e < 0) {
                    rb5Var.run();
                } else {
                    e.q.add(rb5Var);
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
                if (((xe5) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.i4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        cn.r(this);
        this.d.n(this, j38.i4);
        this.e.run();
    }
}

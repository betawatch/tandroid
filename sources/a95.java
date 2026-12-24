// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class a95 implements Runnable, tw7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ xw7 d;
    public final /* synthetic */ xo6 e;
    public final /* synthetic */ c f;
    public final /* synthetic */ int h;

    public a95(xw7 xw7Var, xo6 xo6Var, c cVar, int i) {
        this.d = xw7Var;
        this.e = xo6Var;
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
                u95 e = u95.e(this.h);
                mn4 mn4Var = new mn4(this, (byte) 28);
                e.j(false);
                if (e.e < 0) {
                    mn4Var.run();
                } else {
                    e.q.add(mn4Var);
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
                if (((i95) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.h4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        bm.r(this);
        this.d.n(this, xw7.h4);
        this.e.run();
    }
}

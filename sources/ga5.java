// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ga5 implements Runnable, ax7 {
    public boolean a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ ex7 d;
    public final /* synthetic */ dn6 e;
    public final /* synthetic */ c f;
    public final /* synthetic */ int h;

    public ga5(ex7 ex7Var, dn6 dn6Var, c cVar, int i) {
        this.d = ex7Var;
        this.e = dn6Var;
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
                bb5 e = bb5.e(this.h);
                s45 s45Var = new s45(this, (byte) 6);
                e.k(false);
                if (e.e < 0) {
                    s45Var.run();
                } else {
                    e.v.add(s45Var);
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
                if (((oa5) obj).d) {
                    return;
                }
            }
            run();
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.i4) {
            a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        nm.r(this);
        this.d.n(this, ex7.i4);
        this.e.run();
    }
}

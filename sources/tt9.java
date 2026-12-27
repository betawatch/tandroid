// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tt9 implements m28 {
    public final int a;
    public final long b;
    public final kfb c;
    public final kt9 d;
    public le5 e;
    public final ot9 f = new ot9(this, (byte) 6);
    public pt9 h;
    public boolean n;

    public tt9(int i, long j) {
        this.a = i;
        this.b = j;
        kfb kfbVar = new kfb(i, 0L, false);
        this.c = kfbVar;
        kfbVar.p = j;
        kt9 kt9Var = new kt9(i, j, new sh7(this, (byte) 29));
        kt9Var.y = true;
        this.d = kt9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        q28.f(this.a).b(this, q28.M3);
        this.c.a();
        this.d.q(false);
        if (wp7.w1(this.a).r4.C0.f) {
            le5 D = c.F(this.a).D();
            this.e = D;
            ot9 ot9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(ot9Var)) {
                arrayList.add(ot9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (this.n) {
            q28.f(this.a).n(this, q28.M3);
            this.c.f();
            this.d.i();
            le5 le5Var = this.e;
            if (le5Var != null) {
                le5Var.d.remove(this.f);
                this.e = null;
            }
            this.n = false;
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pt9 pt9Var;
        if (i == q28.M3 && objArr[1] == this.c && (pt9Var = this.h) != null) {
            pt9Var.run();
        }
    }
}

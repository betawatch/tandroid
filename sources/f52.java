// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class f52 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ fg9 e;

    public /* synthetic */ f52(fg9 fg9Var, ViewGroup viewGroup, db7 db7Var, boolean z, byte b) {
        this.a = b;
        this.e = fg9Var;
        this.d = viewGroup;
        this.b = db7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        fg9 fg9Var = this.e;
        ViewGroup viewGroup = this.d;
        db7 db7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                loa loaVar = (loa) viewGroup;
                loaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                g52 g52Var = (g52) fg9Var;
                rk4 rk4Var = g52Var.I;
                h52 h52Var = g52Var.Y;
                if (!h52Var.d.h2.M()) {
                    loaVar.b(false, z);
                    break;
                } else {
                    int f1 = db7Var.f1();
                    rk4Var.a = db7.B0(db7Var.k);
                    rk4Var.b = f1;
                    loaVar.b(h52Var.i0.containsKey(rk4Var), z);
                    break;
                }
            case 1:
                ki3 ki3Var = (ki3) viewGroup;
                ki3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var = ((sk4) fg9Var).c;
                if (!zk4Var.p0.u()) {
                    ki3Var.c0(false, z);
                    break;
                } else {
                    rk4 rk4Var2 = zk4Var.T;
                    int f12 = db7Var.f1();
                    rk4Var2.a = db7.B0(db7Var.k);
                    rk4Var2.b = f12;
                    ki3Var.c0(zk4Var.p0.b(zk4Var.T), z);
                    break;
                }
            case 2:
                loa loaVar2 = (loa) viewGroup;
                loaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var2 = ((uk4) fg9Var).w;
                if (!zk4Var2.p0.u()) {
                    loaVar2.b(false, z);
                    break;
                } else {
                    rk4 rk4Var3 = zk4Var2.T;
                    int f13 = db7Var.f1();
                    rk4Var3.a = db7.B0(db7Var.k);
                    rk4Var3.b = f13;
                    loaVar2.b(zk4Var2.p0.b(zk4Var2.T), z);
                    break;
                }
            case 3:
                hoa hoaVar = (hoa) viewGroup;
                hoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var3 = ((uk4) fg9Var).w;
                if (!zk4Var3.p0.u()) {
                    hoaVar.e(false, z);
                    break;
                } else {
                    rk4 rk4Var4 = zk4Var3.T;
                    int f14 = db7Var.f1();
                    rk4Var4.a = db7.B0(db7Var.k);
                    rk4Var4.b = f14;
                    hoaVar.e(zk4Var3.p0.b(zk4Var3.T), z);
                    break;
                }
            default:
                ooa ooaVar = (ooa) viewGroup;
                ooaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zk4 zk4Var4 = ((wk4) fg9Var).w;
                if (!zk4Var4.p0.u()) {
                    ooaVar.f(false, z);
                    break;
                } else {
                    rk4 rk4Var5 = zk4Var4.T;
                    int f15 = db7Var.f1();
                    rk4Var5.a = db7.B0(db7Var.k);
                    rk4Var5.b = f15;
                    ooaVar.f(zk4Var4.p0.b(zk4Var4.T), z);
                    break;
                }
        }
        return true;
    }
}

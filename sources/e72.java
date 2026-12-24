// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e72 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ to9 e;

    public /* synthetic */ e72(to9 to9Var, ViewGroup viewGroup, fi7 fi7Var, boolean z, byte b) {
        this.a = b;
        this.e = to9Var;
        this.d = viewGroup;
        this.b = fi7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        to9 to9Var = this.e;
        ViewGroup viewGroup = this.d;
        fi7 fi7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                aya ayaVar = (aya) viewGroup;
                ayaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                f72 f72Var = (f72) to9Var;
                op4 op4Var = f72Var.L;
                g72 g72Var = f72Var.b0;
                if (!g72Var.d.k2.M()) {
                    ayaVar.b(false, z);
                    break;
                } else {
                    int i1 = fi7Var.i1();
                    op4Var.a = fi7.E0(fi7Var.k);
                    op4Var.b = i1;
                    ayaVar.b(g72Var.l0.containsKey(op4Var), z);
                    break;
                }
            case 1:
                cm3 cm3Var = (cm3) viewGroup;
                cm3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                xp4 xp4Var = ((pp4) to9Var).c;
                if (!xp4Var.s0.r()) {
                    cm3Var.a0(false, z);
                    break;
                } else {
                    op4 op4Var2 = xp4Var.W;
                    int i12 = fi7Var.i1();
                    op4Var2.a = fi7.E0(fi7Var.k);
                    op4Var2.b = i12;
                    cm3Var.a0(xp4Var.s0.b(xp4Var.W), z);
                    break;
                }
            case 2:
                aya ayaVar2 = (aya) viewGroup;
                ayaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                xp4 xp4Var2 = ((rp4) to9Var).w;
                if (!xp4Var2.s0.r()) {
                    ayaVar2.b(false, z);
                    break;
                } else {
                    op4 op4Var3 = xp4Var2.W;
                    int i13 = fi7Var.i1();
                    op4Var3.a = fi7.E0(fi7Var.k);
                    op4Var3.b = i13;
                    ayaVar2.b(xp4Var2.s0.b(xp4Var2.W), z);
                    break;
                }
            case 3:
                wxa wxaVar = (wxa) viewGroup;
                wxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                xp4 xp4Var3 = ((rp4) to9Var).w;
                if (!xp4Var3.s0.r()) {
                    wxaVar.e(false, z);
                    break;
                } else {
                    op4 op4Var4 = xp4Var3.W;
                    int i14 = fi7Var.i1();
                    op4Var4.a = fi7.E0(fi7Var.k);
                    op4Var4.b = i14;
                    wxaVar.e(xp4Var3.s0.b(xp4Var3.W), z);
                    break;
                }
            default:
                dya dyaVar = (dya) viewGroup;
                dyaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                xp4 xp4Var4 = ((tp4) to9Var).w;
                if (!xp4Var4.s0.r()) {
                    dyaVar.f(false, z);
                    break;
                } else {
                    op4 op4Var5 = xp4Var4.W;
                    int i15 = fi7Var.i1();
                    op4Var5.a = fi7.E0(fi7Var.k);
                    op4Var5.b = i15;
                    dyaVar.f(xp4Var4.s0.b(xp4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}

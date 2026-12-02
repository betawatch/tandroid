// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class n42 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z77 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ tb9 e;

    public /* synthetic */ n42(tb9 tb9Var, ViewGroup viewGroup, z77 z77Var, boolean z, byte b) {
        this.a = b;
        this.e = tb9Var;
        this.d = viewGroup;
        this.b = z77Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        tb9 tb9Var = this.e;
        ViewGroup viewGroup = this.d;
        z77 z77Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                yja yjaVar = (yja) viewGroup;
                yjaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                o42 o42Var = (o42) tb9Var;
                ri4 ri4Var = o42Var.I;
                p42 p42Var = o42Var.Y;
                if (!p42Var.d.h2.N()) {
                    yjaVar.b(false, z);
                    break;
                } else {
                    int e1 = z77Var.e1();
                    ri4Var.a = z77.B0(z77Var.k);
                    ri4Var.b = e1;
                    yjaVar.b(p42Var.i0.containsKey(ri4Var), z);
                    break;
                }
            case 1:
                tg3 tg3Var = (tg3) viewGroup;
                tg3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                zi4 zi4Var = ((si4) tb9Var).c;
                if (!zi4Var.p0.j0()) {
                    tg3Var.d0(false, z);
                    break;
                } else {
                    ri4 ri4Var2 = zi4Var.T;
                    int e12 = z77Var.e1();
                    ri4Var2.a = z77.B0(z77Var.k);
                    ri4Var2.b = e12;
                    tg3Var.d0(zi4Var.p0.f(zi4Var.T), z);
                    break;
                }
            case 2:
                yja yjaVar2 = (yja) viewGroup;
                yjaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                zi4 zi4Var2 = ((ui4) tb9Var).w;
                if (!zi4Var2.p0.j0()) {
                    yjaVar2.b(false, z);
                    break;
                } else {
                    ri4 ri4Var3 = zi4Var2.T;
                    int e13 = z77Var.e1();
                    ri4Var3.a = z77.B0(z77Var.k);
                    ri4Var3.b = e13;
                    yjaVar2.b(zi4Var2.p0.f(zi4Var2.T), z);
                    break;
                }
            case 3:
                uja ujaVar = (uja) viewGroup;
                ujaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zi4 zi4Var3 = ((ui4) tb9Var).w;
                if (!zi4Var3.p0.j0()) {
                    ujaVar.e(false, z);
                    break;
                } else {
                    ri4 ri4Var4 = zi4Var3.T;
                    int e14 = z77Var.e1();
                    ri4Var4.a = z77.B0(z77Var.k);
                    ri4Var4.b = e14;
                    ujaVar.e(zi4Var3.p0.f(zi4Var3.T), z);
                    break;
                }
            default:
                bka bkaVar = (bka) viewGroup;
                bkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                zi4 zi4Var4 = ((wi4) tb9Var).w;
                if (!zi4Var4.p0.j0()) {
                    bkaVar.f(false, z);
                    break;
                } else {
                    ri4 ri4Var5 = zi4Var4.T;
                    int e15 = z77Var.e1();
                    ri4Var5.a = z77.B0(z77Var.k);
                    ri4Var5.b = e15;
                    bkaVar.f(zi4Var4.p0.f(zi4Var4.T), z);
                    break;
                }
        }
        return true;
    }
}

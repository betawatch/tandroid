// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class a52 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t87 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ lc9 e;

    public /* synthetic */ a52(lc9 lc9Var, ViewGroup viewGroup, t87 t87Var, boolean z, byte b) {
        this.a = b;
        this.e = lc9Var;
        this.d = viewGroup;
        this.b = t87Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        lc9 lc9Var = this.e;
        ViewGroup viewGroup = this.d;
        t87 t87Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                oka okaVar = (oka) viewGroup;
                okaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                b52 b52Var = (b52) lc9Var;
                mj4 mj4Var = b52Var.I;
                c52 c52Var = b52Var.Y;
                if (!c52Var.d.h2.N()) {
                    okaVar.b(false, z);
                    break;
                } else {
                    int e1 = t87Var.e1();
                    mj4Var.a = t87.B0(t87Var.k);
                    mj4Var.b = e1;
                    okaVar.b(c52Var.i0.containsKey(mj4Var), z);
                    break;
                }
            case 1:
                mh3 mh3Var = (mh3) viewGroup;
                mh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var = ((nj4) lc9Var).c;
                if (!uj4Var.p0.x0()) {
                    mh3Var.e0(false, z);
                    break;
                } else {
                    mj4 mj4Var2 = uj4Var.T;
                    int e12 = t87Var.e1();
                    mj4Var2.a = t87.B0(t87Var.k);
                    mj4Var2.b = e12;
                    mh3Var.e0(uj4Var.p0.f(uj4Var.T), z);
                    break;
                }
            case 2:
                oka okaVar2 = (oka) viewGroup;
                okaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var2 = ((pj4) lc9Var).w;
                if (!uj4Var2.p0.x0()) {
                    okaVar2.b(false, z);
                    break;
                } else {
                    mj4 mj4Var3 = uj4Var2.T;
                    int e13 = t87Var.e1();
                    mj4Var3.a = t87.B0(t87Var.k);
                    mj4Var3.b = e13;
                    okaVar2.b(uj4Var2.p0.f(uj4Var2.T), z);
                    break;
                }
            case 3:
                kka kkaVar = (kka) viewGroup;
                kkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var3 = ((pj4) lc9Var).w;
                if (!uj4Var3.p0.x0()) {
                    kkaVar.e(false, z);
                    break;
                } else {
                    mj4 mj4Var4 = uj4Var3.T;
                    int e14 = t87Var.e1();
                    mj4Var4.a = t87.B0(t87Var.k);
                    mj4Var4.b = e14;
                    kkaVar.e(uj4Var3.p0.f(uj4Var3.T), z);
                    break;
                }
            default:
                rka rkaVar = (rka) viewGroup;
                rkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                uj4 uj4Var4 = ((rj4) lc9Var).w;
                if (!uj4Var4.p0.x0()) {
                    rkaVar.f(false, z);
                    break;
                } else {
                    mj4 mj4Var5 = uj4Var4.T;
                    int e15 = t87Var.e1();
                    mj4Var5.a = t87.B0(t87Var.k);
                    mj4Var5.b = e15;
                    rkaVar.f(uj4Var4.p0.f(uj4Var4.T), z);
                    break;
                }
        }
        return true;
    }
}

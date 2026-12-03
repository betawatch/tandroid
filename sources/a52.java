// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a52 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s87 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ kc9 e;

    public /* synthetic */ a52(kc9 kc9Var, ViewGroup viewGroup, s87 s87Var, boolean z, byte b) {
        this.a = b;
        this.e = kc9Var;
        this.d = viewGroup;
        this.b = s87Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        kc9 kc9Var = this.e;
        ViewGroup viewGroup = this.d;
        s87 s87Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                nka nkaVar = (nka) viewGroup;
                nkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                b52 b52Var = (b52) kc9Var;
                lj4 lj4Var = b52Var.I;
                c52 c52Var = b52Var.Y;
                if (!c52Var.d.h2.N()) {
                    nkaVar.b(false, z);
                    break;
                } else {
                    int e1 = s87Var.e1();
                    lj4Var.a = s87.B0(s87Var.k);
                    lj4Var.b = e1;
                    nkaVar.b(c52Var.i0.containsKey(lj4Var), z);
                    break;
                }
            case 1:
                mh3 mh3Var = (mh3) viewGroup;
                mh3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                tj4 tj4Var = ((mj4) kc9Var).c;
                if (!tj4Var.p0.x0()) {
                    mh3Var.e0(false, z);
                    break;
                } else {
                    lj4 lj4Var2 = tj4Var.T;
                    int e12 = s87Var.e1();
                    lj4Var2.a = s87.B0(s87Var.k);
                    lj4Var2.b = e12;
                    mh3Var.e0(tj4Var.p0.f(tj4Var.T), z);
                    break;
                }
            case 2:
                nka nkaVar2 = (nka) viewGroup;
                nkaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                tj4 tj4Var2 = ((oj4) kc9Var).w;
                if (!tj4Var2.p0.x0()) {
                    nkaVar2.b(false, z);
                    break;
                } else {
                    lj4 lj4Var3 = tj4Var2.T;
                    int e13 = s87Var.e1();
                    lj4Var3.a = s87.B0(s87Var.k);
                    lj4Var3.b = e13;
                    nkaVar2.b(tj4Var2.p0.f(tj4Var2.T), z);
                    break;
                }
            case 3:
                jka jkaVar = (jka) viewGroup;
                jkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                tj4 tj4Var3 = ((oj4) kc9Var).w;
                if (!tj4Var3.p0.x0()) {
                    jkaVar.e(false, z);
                    break;
                } else {
                    lj4 lj4Var4 = tj4Var3.T;
                    int e14 = s87Var.e1();
                    lj4Var4.a = s87.B0(s87Var.k);
                    lj4Var4.b = e14;
                    jkaVar.e(tj4Var3.p0.f(tj4Var3.T), z);
                    break;
                }
            default:
                qka qkaVar = (qka) viewGroup;
                qkaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                tj4 tj4Var4 = ((qj4) kc9Var).w;
                if (!tj4Var4.p0.x0()) {
                    qkaVar.f(false, z);
                    break;
                } else {
                    lj4 lj4Var5 = tj4Var4.T;
                    int e15 = s87Var.e1();
                    lj4Var5.a = s87.B0(s87Var.k);
                    lj4Var5.b = e15;
                    qkaVar.f(tj4Var4.p0.f(tj4Var4.T), z);
                    break;
                }
        }
        return true;
    }
}

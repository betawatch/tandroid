// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h62 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ug7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ an9 e;

    public /* synthetic */ h62(an9 an9Var, ViewGroup viewGroup, ug7 ug7Var, boolean z, byte b) {
        this.a = b;
        this.e = an9Var;
        this.d = viewGroup;
        this.b = ug7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        an9 an9Var = this.e;
        ViewGroup viewGroup = this.d;
        ug7 ug7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                jwa jwaVar = (jwa) viewGroup;
                jwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                i62 i62Var = (i62) an9Var;
                ho4 ho4Var = i62Var.L;
                j62 j62Var = i62Var.b0;
                if (!j62Var.d.k2.K()) {
                    jwaVar.b(false, z);
                    break;
                } else {
                    int f1 = ug7Var.f1();
                    ho4Var.a = ug7.B0(ug7Var.k);
                    ho4Var.b = f1;
                    jwaVar.b(j62Var.l0.containsKey(ho4Var), z);
                    break;
                }
            case 1:
                yk3 yk3Var = (yk3) viewGroup;
                yk3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                po4 po4Var = ((io4) an9Var).c;
                if (!po4Var.s0.k()) {
                    yk3Var.b0(false, z);
                    break;
                } else {
                    ho4 ho4Var2 = po4Var.W;
                    int f12 = ug7Var.f1();
                    ho4Var2.a = ug7.B0(ug7Var.k);
                    ho4Var2.b = f12;
                    yk3Var.b0(po4Var.s0.b(po4Var.W), z);
                    break;
                }
            case 2:
                jwa jwaVar2 = (jwa) viewGroup;
                jwaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                po4 po4Var2 = ((ko4) an9Var).w;
                if (!po4Var2.s0.k()) {
                    jwaVar2.b(false, z);
                    break;
                } else {
                    ho4 ho4Var3 = po4Var2.W;
                    int f13 = ug7Var.f1();
                    ho4Var3.a = ug7.B0(ug7Var.k);
                    ho4Var3.b = f13;
                    jwaVar2.b(po4Var2.s0.b(po4Var2.W), z);
                    break;
                }
            case 3:
                fwa fwaVar = (fwa) viewGroup;
                fwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                po4 po4Var3 = ((ko4) an9Var).w;
                if (!po4Var3.s0.k()) {
                    fwaVar.e(false, z);
                    break;
                } else {
                    ho4 ho4Var4 = po4Var3.W;
                    int f14 = ug7Var.f1();
                    ho4Var4.a = ug7.B0(ug7Var.k);
                    ho4Var4.b = f14;
                    fwaVar.e(po4Var3.s0.b(po4Var3.W), z);
                    break;
                }
            default:
                mwa mwaVar = (mwa) viewGroup;
                mwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                po4 po4Var4 = ((mo4) an9Var).w;
                if (!po4Var4.s0.k()) {
                    mwaVar.f(false, z);
                    break;
                } else {
                    ho4 ho4Var5 = po4Var4.W;
                    int f15 = ug7Var.f1();
                    ho4Var5.a = ug7.B0(ug7Var.k);
                    ho4Var5.b = f15;
                    mwaVar.f(po4Var4.s0.b(po4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}

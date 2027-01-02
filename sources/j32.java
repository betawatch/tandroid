// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j32 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n57 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ z79 e;

    public /* synthetic */ j32(z79 z79Var, ViewGroup viewGroup, n57 n57Var, boolean z, byte b) {
        this.a = b;
        this.e = z79Var;
        this.d = viewGroup;
        this.b = n57Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        z79 z79Var = this.e;
        ViewGroup viewGroup = this.d;
        n57 n57Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                aea aeaVar = (aea) viewGroup;
                aeaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                k32 k32Var = (k32) z79Var;
                jh4 jh4Var = k32Var.L;
                l32 l32Var = k32Var.b0;
                if (!l32Var.d.k2.N()) {
                    aeaVar.b(false, z);
                    break;
                } else {
                    int j1 = n57Var.j1();
                    jh4Var.a = n57.E0(n57Var.k);
                    jh4Var.b = j1;
                    aeaVar.b(l32Var.l0.containsKey(jh4Var), z);
                    break;
                }
            case 1:
                fg3 fg3Var = (fg3) viewGroup;
                fg3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                oh4 oh4Var = (oh4) ((xc) z79Var).d;
                if (!oh4Var.s0.r()) {
                    fg3Var.Y(false, z);
                    break;
                } else {
                    jh4 jh4Var2 = oh4Var.W;
                    int j12 = n57Var.j1();
                    jh4Var2.a = n57.E0(n57Var.k);
                    jh4Var2.b = j12;
                    fg3Var.Y(oh4Var.s0.a(oh4Var.W), z);
                    break;
                }
            case 2:
                aea aeaVar2 = (aea) viewGroup;
                aeaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                oh4 oh4Var2 = ((lh4) z79Var).w;
                if (!oh4Var2.s0.r()) {
                    aeaVar2.b(false, z);
                    break;
                } else {
                    jh4 jh4Var3 = oh4Var2.W;
                    int j13 = n57Var.j1();
                    jh4Var3.a = n57.E0(n57Var.k);
                    jh4Var3.b = j13;
                    aeaVar2.b(oh4Var2.s0.a(oh4Var2.W), z);
                    break;
                }
            case 3:
                wda wdaVar = (wda) viewGroup;
                wdaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                oh4 oh4Var3 = ((lh4) z79Var).w;
                if (!oh4Var3.s0.r()) {
                    wdaVar.e(false, z);
                    break;
                } else {
                    jh4 jh4Var4 = oh4Var3.W;
                    int j14 = n57Var.j1();
                    jh4Var4.a = n57.E0(n57Var.k);
                    jh4Var4.b = j14;
                    wdaVar.e(oh4Var3.s0.a(oh4Var3.W), z);
                    break;
                }
            default:
                dea deaVar = (dea) viewGroup;
                deaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                oh4 oh4Var4 = ((mh4) z79Var).w;
                if (!oh4Var4.s0.r()) {
                    deaVar.f(false, z);
                    break;
                } else {
                    jh4 jh4Var5 = oh4Var4.W;
                    int j15 = n57Var.j1();
                    jh4Var5.a = n57.E0(n57Var.k);
                    jh4Var5.b = j15;
                    deaVar.f(oh4Var4.s0.a(oh4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}

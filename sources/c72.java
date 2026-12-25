// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c72 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ tn9 e;

    public /* synthetic */ c72(tn9 tn9Var, ViewGroup viewGroup, qh7 qh7Var, boolean z, byte b) {
        this.a = b;
        this.e = tn9Var;
        this.d = viewGroup;
        this.b = qh7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        tn9 tn9Var = this.e;
        ViewGroup viewGroup = this.d;
        qh7 qh7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                zwa zwaVar = (zwa) viewGroup;
                zwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                d72 d72Var = (d72) tn9Var;
                mp4 mp4Var = d72Var.L;
                e72 e72Var = d72Var.b0;
                if (!e72Var.d.k2.N()) {
                    zwaVar.b(false, z);
                    break;
                } else {
                    int i1 = qh7Var.i1();
                    mp4Var.a = qh7.E0(qh7Var.k);
                    mp4Var.b = i1;
                    zwaVar.b(e72Var.l0.containsKey(mp4Var), z);
                    break;
                }
            case 1:
                am3 am3Var = (am3) viewGroup;
                am3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var = ((np4) tn9Var).c;
                if (!vp4Var.s0.r()) {
                    am3Var.a0(false, z);
                    break;
                } else {
                    mp4 mp4Var2 = vp4Var.W;
                    int i12 = qh7Var.i1();
                    mp4Var2.a = qh7.E0(qh7Var.k);
                    mp4Var2.b = i12;
                    am3Var.a0(vp4Var.s0.b(vp4Var.W), z);
                    break;
                }
            case 2:
                zwa zwaVar2 = (zwa) viewGroup;
                zwaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var2 = ((pp4) tn9Var).w;
                if (!vp4Var2.s0.r()) {
                    zwaVar2.b(false, z);
                    break;
                } else {
                    mp4 mp4Var3 = vp4Var2.W;
                    int i13 = qh7Var.i1();
                    mp4Var3.a = qh7.E0(qh7Var.k);
                    mp4Var3.b = i13;
                    zwaVar2.b(vp4Var2.s0.b(vp4Var2.W), z);
                    break;
                }
            case 3:
                vwa vwaVar = (vwa) viewGroup;
                vwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var3 = ((pp4) tn9Var).w;
                if (!vp4Var3.s0.r()) {
                    vwaVar.e(false, z);
                    break;
                } else {
                    mp4 mp4Var4 = vp4Var3.W;
                    int i14 = qh7Var.i1();
                    mp4Var4.a = qh7.E0(qh7Var.k);
                    mp4Var4.b = i14;
                    vwaVar.e(vp4Var3.s0.b(vp4Var3.W), z);
                    break;
                }
            default:
                cxa cxaVar = (cxa) viewGroup;
                cxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                vp4 vp4Var4 = ((rp4) tn9Var).w;
                if (!vp4Var4.s0.r()) {
                    cxaVar.f(false, z);
                    break;
                } else {
                    mp4 mp4Var5 = vp4Var4.W;
                    int i15 = qh7Var.i1();
                    mp4Var5.a = qh7.E0(qh7Var.k);
                    mp4Var5.b = i15;
                    cxaVar.f(vp4Var4.s0.b(vp4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}

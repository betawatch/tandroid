// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc3 implements we6, af9, ve9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fc3(al alVar, int i, oo8 oo8Var, oo8 oo8Var2) {
        this.b = alVar;
        this.a = i;
    }

    @Override // af9
    public final boolean f(int i, View view) {
        uc9 uc9Var;
        vc9 vc9Var = (vc9) this.b;
        if (this.a == 5 || (uc9Var = vc9Var.k0) == null || !(view instanceof tc9)) {
            return false;
        }
        uc9Var.B(vc9Var, ((tc9) view).e, true, false);
        return true;
    }

    @Override // we6
    public final void invoke(Object obj) {
        al alVar = (al) this.b;
        bl blVar = (bl) obj;
        blVar.getClass();
        blVar.w(alVar, this.a);
    }

    @Override // ve9
    public final int run() {
        xwa xwaVar = (xwa) this.b;
        return xwaVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}

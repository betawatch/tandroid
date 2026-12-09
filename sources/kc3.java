// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc3 implements ud6, xe9, se9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kc3(ok okVar, int i, do8 do8Var, do8 do8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        mc9 mc9Var;
        nc9 nc9Var = (nc9) this.b;
        if (this.a == 5 || (mc9Var = nc9Var.h0) == null || !(view instanceof lc9)) {
            return false;
        }
        mc9Var.m(nc9Var, ((lc9) view).e, true, false);
        return true;
    }

    @Override // ud6
    public final void invoke(Object obj) {
        ok okVar = (ok) this.b;
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y(okVar, this.a);
    }

    @Override // se9
    public final int run() {
        fxa fxaVar = (fxa) this.b;
        return fxaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}

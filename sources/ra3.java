// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ra3 implements mb6, hb9, cb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ra3(cl clVar, int i, ml8 ml8Var, ml8 ml8Var2) {
        this.b = clVar;
        this.a = i;
    }

    @Override // hb9
    public final boolean f(int i, View view) {
        b99 b99Var;
        c99 c99Var = (c99) this.b;
        if (this.a == 5 || (b99Var = c99Var.k0) == null || !(view instanceof a99)) {
            return false;
        }
        b99Var.o0(c99Var, ((a99) view).e, true, false);
        return true;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        cl clVar = (cl) this.b;
        dl dlVar = (dl) obj;
        dlVar.getClass();
        dlVar.w(clVar, this.a);
    }

    @Override // cb9
    public final int run() {
        asa asaVar = (asa) this.b;
        return asaVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ra3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}

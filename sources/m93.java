// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class m93 implements j96, q79, l79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m93(cl clVar, int i, si8 si8Var, si8 si8Var2) {
        this.b = clVar;
        this.a = i;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        n59 n59Var;
        o59 o59Var = (o59) this.b;
        if (this.a == 5 || (n59Var = o59Var.k0) == null || !(view instanceof m59)) {
            return false;
        }
        n59Var.R(o59Var, ((m59) view).e, true, false);
        return true;
    }

    @Override // j96
    public final void invoke(Object obj) {
        cl clVar = (cl) this.b;
        dl dlVar = (dl) obj;
        dlVar.getClass();
        dlVar.w(clVar, this.a);
    }

    @Override // l79
    public final int run() {
        ena enaVar = (ena) this.b;
        return enaVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m93(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}

// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cf3 implements bl6, eo9, zn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cf3(nl nlVar, int i, yw8 yw8Var, yw8 yw8Var2) {
        this.b = nlVar;
        this.a = i;
    }

    @Override // eo9
    public final boolean e(int i, View view) {
        ul9 ul9Var;
        vl9 vl9Var = (vl9) this.b;
        if (this.a == 5 || (ul9Var = vl9Var.k0) == null || !(view instanceof tl9)) {
            return false;
        }
        ul9Var.o(vl9Var, ((tl9) view).e, true, false);
        return true;
    }

    @Override // bl6
    public final void invoke(Object obj) {
        nl nlVar = (nl) this.b;
        ol olVar = (ol) obj;
        olVar.getClass();
        olVar.v(nlVar, this.a);
    }

    @Override // zn9
    public final int run() {
        z7b z7bVar = (z7b) this.b;
        return z7bVar.a.J1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cf3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}

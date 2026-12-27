// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dx7 implements qd1, ste {
    public final sd1 a;
    public final /* synthetic */ ex7 b;

    public dx7(ex7 ex7Var, sd1 sd1Var) {
        this.b = ex7Var;
        this.a = sd1Var;
    }

    @Override // ste
    public final void a(kga kgaVar, int i) {
        this.a.a(kgaVar, i);
    }

    @Override // qd1
    public final cy2 b(Object obj, l15 l15Var) {
        ex7 ex7Var = this.b;
        rd1 rd1Var = new rd1(ex7Var, this);
        cy2 E = this.a.E((fce) obj, rd1Var);
        if (E != null) {
            ex7.h.set(ex7Var, null);
        }
        return E;
    }

    @Override // qd1
    public final void e(Object obj) {
        this.a.e(obj);
    }

    @Override // o13
    public final b23 getContext() {
        return this.a.e;
    }

    @Override // o13
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}

// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pt5 extends rs5 {
    public final /* synthetic */ at5 c;

    public pt5(at5 at5Var) {
        this.c = at5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        at5 at5Var = this.c;
        switch (at5Var.d) {
            case 0:
                dx7 dx7Var = ((eg9) at5Var.e).e;
                q4f.j(i, dx7Var.c);
                return new cx7(dx7Var, i);
            default:
                dx7 dx7Var2 = ((eg9) at5Var.e).e;
                q4f.j(i, dx7Var2.c);
                return dx7Var2.a[i];
        }
    }

    @Override // ls5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}

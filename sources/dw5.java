// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class dw5 extends dv5 {
    public final /* synthetic */ mv5 c;

    public dw5(mv5 mv5Var) {
        this.c = mv5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        mv5 mv5Var = this.c;
        switch (mv5Var.d) {
            case 0:
                jz7 jz7Var = ((uh9) mv5Var.e).e;
                evh.j(i, jz7Var.c);
                return new iz7(jz7Var, i);
            default:
                jz7 jz7Var2 = ((uh9) mv5Var.e).e;
                evh.j(i, jz7Var2.c);
                return jz7Var2.a[i];
        }
    }

    @Override // yu5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}

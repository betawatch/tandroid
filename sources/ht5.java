// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ht5 extends js5 {
    public final /* synthetic */ ss5 c;

    public ht5(ss5 ss5Var) {
        this.c = ss5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ss5 ss5Var = this.c;
        switch (ss5Var.d) {
            case 0:
                uv7 uv7Var = ((ze9) ss5Var.e).e;
                w2f.j(i, uv7Var.c);
                return new tv7(uv7Var, i);
            default:
                uv7 uv7Var2 = ((ze9) ss5Var.e).e;
                w2f.j(i, uv7Var2.c);
                return uv7Var2.a[i];
        }
    }

    @Override // ds5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}

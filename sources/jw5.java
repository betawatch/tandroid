// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jw5 extends lv5 {
    public final /* synthetic */ uv5 c;

    public jw5(uv5 uv5Var) {
        this.c = uv5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        uv5 uv5Var = this.c;
        switch (uv5Var.d) {
            case 0:
                j08 j08Var = ((mk9) uv5Var.e).e;
                vaf.j(i, j08Var.c);
                return new i08(j08Var, i);
            default:
                j08 j08Var2 = ((mk9) uv5Var.e).e;
                vaf.j(i, j08Var2.c);
                return j08Var2.a[i];
        }
    }

    @Override // fv5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}

// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ms5 extends or5 {
    public final /* synthetic */ xr5 c;

    public ms5(xr5 xr5Var) {
        this.c = xr5Var;
    }

    @Override // java.util.List
    public final Object get(int i) {
        xr5 xr5Var = this.c;
        switch (xr5Var.d) {
            case 0:
                ev7 ev7Var = ((je9) xr5Var.e).e;
                y1f.j(i, ev7Var.c);
                return new dv7(ev7Var, i);
            default:
                ev7 ev7Var2 = ((je9) xr5Var.e).e;
                y1f.j(i, ev7Var2.c);
                return ev7Var2.a[i];
        }
    }

    @Override // ir5
    public final boolean m() {
        return this.c.m();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.c.size();
    }
}

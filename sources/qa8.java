// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qa8 implements ne9 {
    public static final ft7 c = new ft7(14);
    public static final ov2 d = new ov2(6);
    public fk3 a;
    public volatile ne9 b;

    public qa8(ft7 ft7Var, ne9 ne9Var) {
        this.a = ft7Var;
        this.b = ne9Var;
    }

    public final void a(fk3 fk3Var) {
        ne9 ne9Var;
        ne9 ne9Var2;
        ne9 ne9Var3 = this.b;
        ov2 ov2Var = d;
        if (ne9Var3 != ov2Var) {
            fk3Var.k(ne9Var3);
            return;
        }
        synchronized (this) {
            ne9Var = this.b;
            if (ne9Var != ov2Var) {
                ne9Var2 = ne9Var;
            } else {
                this.a = new wu6(this.a, fk3Var, (byte) 15);
                ne9Var2 = null;
            }
        }
        if (ne9Var2 != null) {
            fk3Var.k(ne9Var);
        }
    }

    @Override // ne9
    public final Object get() {
        return this.b.get();
    }
}

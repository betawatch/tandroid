// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class lmd implements ch1 {
    public final djd a;

    public lmd(djd djdVar) {
        this.a = djdVar;
    }

    @Override // ch1
    public final void a(zod zodVar) {
        x1f.i(zodVar, "channel must not be null");
    }

    @Override // ch1
    public final void b(zod zodVar) {
        x1f.i(zodVar, "channel must not be null");
    }

    @Override // ch1
    public final void c(zod zodVar) {
        x1f.i(zodVar, "channel must not be null");
    }

    @Override // ch1
    public final void d(zod zodVar) {
        x1f.i(zodVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && lmd.class == obj.getClass() && this.a == ((lmd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

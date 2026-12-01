// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

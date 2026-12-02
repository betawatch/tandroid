// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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

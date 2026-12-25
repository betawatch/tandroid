// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j3e implements qj1 {
    public final dod a;

    public j3e(dod dodVar) {
        this.a = dodVar;
    }

    @Override // qj1
    public final void a(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    @Override // qj1
    public final void b(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    @Override // qj1
    public final void c(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    @Override // qj1
    public final void d(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && j3e.class == obj.getClass() && this.a == ((j3e) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

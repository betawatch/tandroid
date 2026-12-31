// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qpg implements nh1 {
    public final shf a;

    public qpg(shf shfVar) {
        this.a = shfVar;
    }

    @Override // nh1
    public final void a(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    @Override // nh1
    public final void b(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    @Override // nh1
    public final void c(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    @Override // nh1
    public final void d(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && qpg.class == obj.getClass() && this.a == ((qpg) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

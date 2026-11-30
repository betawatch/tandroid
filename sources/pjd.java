// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class pjd implements qg1 {
    public final hgd a;

    public pjd(hgd hgdVar) {
        this.a = hgdVar;
    }

    @Override // qg1
    public final void a(cmd cmdVar) {
        vye.i(cmdVar, "channel must not be null");
    }

    @Override // qg1
    public final void b(cmd cmdVar) {
        vye.i(cmdVar, "channel must not be null");
    }

    @Override // qg1
    public final void c(cmd cmdVar) {
        vye.i(cmdVar, "channel must not be null");
    }

    @Override // qg1
    public final void d(cmd cmdVar) {
        vye.i(cmdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pjd.class == obj.getClass() && this.a == ((pjd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class knd implements qh1 {
    public final bkd a;

    public knd(bkd bkdVar) {
        this.a = bkdVar;
    }

    @Override // qh1
    public final void a(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override // qh1
    public final void b(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override // qh1
    public final void c(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override // qh1
    public final void d(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && knd.class == obj.getClass() && this.a == ((knd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

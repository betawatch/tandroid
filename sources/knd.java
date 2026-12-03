// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class knd implements ph1 {
    public final bkd a;

    public knd(bkd bkdVar) {
        this.a = bkdVar;
    }

    @Override // ph1
    public final void a(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override // ph1
    public final void b(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override // ph1
    public final void c(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override // ph1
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

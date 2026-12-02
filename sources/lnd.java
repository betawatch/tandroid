// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lnd implements ph1 {
    public final ckd a;

    public lnd(ckd ckdVar) {
        this.a = ckdVar;
    }

    @Override // ph1
    public final void a(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    @Override // ph1
    public final void b(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    @Override // ph1
    public final void c(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    @Override // ph1
    public final void d(zpd zpdVar) {
        v2f.i(zpdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && lnd.class == obj.getClass() && this.a == ((lnd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

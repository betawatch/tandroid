// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class jrd implements ai1 {
    public final bod a;

    public jrd(bod bodVar) {
        this.a = bodVar;
    }

    @Override // ai1
    public final void a(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    @Override // ai1
    public final void b(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    @Override // ai1
    public final void c(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    @Override // ai1
    public final void d(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && jrd.class == obj.getClass() && this.a == ((jrd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

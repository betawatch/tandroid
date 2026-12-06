// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class fpd implements vh1 {
    public final wld a;

    public fpd(wld wldVar) {
        this.a = wldVar;
    }

    @Override // vh1
    public final void a(trd trdVar) {
        r4f.i(trdVar, "channel must not be null");
    }

    @Override // vh1
    public final void b(trd trdVar) {
        r4f.i(trdVar, "channel must not be null");
    }

    @Override // vh1
    public final void c(trd trdVar) {
        r4f.i(trdVar, "channel must not be null");
    }

    @Override // vh1
    public final void d(trd trdVar) {
        r4f.i(trdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && fpd.class == obj.getClass() && this.a == ((fpd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

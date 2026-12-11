// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rpd implements xh1 {
    public final imd a;

    public rpd(imd imdVar) {
        this.a = imdVar;
    }

    @Override // xh1
    public final void a(fsd fsdVar) {
        f5f.i(fsdVar, "channel must not be null");
    }

    @Override // xh1
    public final void b(fsd fsdVar) {
        f5f.i(fsdVar, "channel must not be null");
    }

    @Override // xh1
    public final void c(fsd fsdVar) {
        f5f.i(fsdVar, "channel must not be null");
    }

    @Override // xh1
    public final void d(fsd fsdVar) {
        f5f.i(fsdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && rpd.class == obj.getClass() && this.a == ((rpd) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

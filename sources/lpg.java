// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lpg implements hh1 {
    public final rhf a;

    public lpg(rhf rhfVar) {
        this.a = rhfVar;
    }

    @Override // hh1
    public final void a(wrg wrgVar) {
        c7i.i(wrgVar, "channel must not be null");
    }

    @Override // hh1
    public final void b(wrg wrgVar) {
        c7i.i(wrgVar, "channel must not be null");
    }

    @Override // hh1
    public final void c(wrg wrgVar) {
        c7i.i(wrgVar, "channel must not be null");
    }

    @Override // hh1
    public final void d(wrg wrgVar) {
        c7i.i(wrgVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && lpg.class == obj.getClass() && this.a == ((lpg) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

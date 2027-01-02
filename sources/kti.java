// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kti implements rti {
    public final hqi a;
    public final bui b;

    public kti(bui buiVar, mri mriVar, hqi hqiVar) {
        this.b = buiVar;
        this.a = hqiVar;
    }

    @Override // rti
    public final void a(Object obj) {
        this.b.getClass();
        aui auiVar = ((tri) obj).zzc;
        if (auiVar.d) {
            auiVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // rti
    public final void b(Object obj, pqf pqfVar) {
        sr2.t(obj);
        throw null;
    }

    @Override // rti
    public final boolean c(tri triVar, tri triVar2) {
        this.b.getClass();
        return triVar.zzc.equals(triVar2.zzc);
    }

    @Override // rti
    public final void d(Object obj, Object obj2) {
        sti.o(this.b, obj, obj2);
    }

    @Override // rti
    public final int e(tri triVar) {
        this.b.getClass();
        aui auiVar = triVar.zzc;
        int i = auiVar.c;
        if (i != -1) {
            return i;
        }
        auiVar.c = 0;
        return 0;
    }

    @Override // rti
    public final int f(tri triVar) {
        this.b.getClass();
        triVar.zzc.getClass();
        return 506991;
    }

    @Override // rti
    public final boolean g(Object obj) {
        sr2.t(obj);
        throw null;
    }

    @Override // rti
    public final tri zzc() {
        hqi hqiVar = this.a;
        return hqiVar instanceof tri ? (tri) ((tri) hqiVar).h(4, null) : ((sri) ((tri) hqiVar).h(5, null)).b();
    }
}

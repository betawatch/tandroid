// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ozf implements vzf {
    public final lwf a;
    public final f0g b;

    public ozf(f0g f0gVar, qxf qxfVar, lwf lwfVar) {
        this.b = f0gVar;
        this.a = lwfVar;
    }

    @Override // vzf
    public final void a(Object obj) {
        this.b.getClass();
        e0g e0gVar = ((xxf) obj).zzc;
        if (e0gVar.d) {
            e0gVar.d = false;
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // vzf
    public final boolean b(xxf xxfVar, xxf xxfVar2) {
        this.b.getClass();
        return xxfVar.zzc.equals(xxfVar2.zzc);
    }

    @Override // vzf
    public final void c(Object obj, Object obj2) {
        wzf.o(this.b, obj, obj2);
    }

    @Override // vzf
    public final int d(xxf xxfVar) {
        this.b.getClass();
        e0g e0gVar = xxfVar.zzc;
        int i = e0gVar.c;
        if (i != -1) {
            return i;
        }
        e0gVar.c = 0;
        return 0;
    }

    @Override // vzf
    public final int e(xxf xxfVar) {
        this.b.getClass();
        xxfVar.zzc.getClass();
        return 506991;
    }

    @Override // vzf
    public final boolean f(Object obj) {
        xu2.t(obj);
        throw null;
    }

    @Override // vzf
    public final void g(Object obj, yfe yfeVar) {
        xu2.t(obj);
        throw null;
    }

    @Override // vzf
    public final xxf zzc() {
        lwf lwfVar = this.a;
        return lwfVar instanceof xxf ? (xxf) ((xxf) lwfVar).h(4, null) : ((wxf) ((xxf) lwfVar).h(5, null)).b();
    }
}

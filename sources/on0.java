// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class on0 implements mn0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f6c b;

    public /* synthetic */ on0(f6c f6cVar, byte b) {
        this.a = b;
        this.b = f6cVar;
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        byte b = this.a;
        f6c f6cVar2 = this.b;
        switch (b) {
            case 0:
                if (pfe.d(ztc.w0, f6cVar2)) {
                    return j6c.p1(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.De, f6cVar));
                }
                return lq2.o(j6c.u0(j6c.De, f6cVar), v18.d4);
            case 1:
                if (pfe.d(ztc.w0, f6cVar2)) {
                    return j6c.p1(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.Ne, f6cVar));
                }
                return lq2.o(j6c.u0(z ? j6c.m8 : j6c.Ne, f6cVar), v18.d4);
            default:
                if (pfe.d(ztc.w0, f6cVar2)) {
                    return j6c.p1(fk6.e(262144) ? 0.85f : 0.76f, j6c.u0(j6c.Ne, f6cVar));
                }
                return lq2.o(j6c.u0(z ? j6c.m8 : j6c.Ne, f6cVar), v18.d4);
        }
    }
}

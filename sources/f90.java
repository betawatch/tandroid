// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class f90 implements j58 {
    public static final f90 a = new f90();
    public static final fi4 b = new fi4("currentCacheSizeBytes", y40.o(y40.n(nc9.class, new yy(1))));
    public static final fi4 c = new fi4("maxCacheSizeBytes", y40.o(y40.n(nc9.class, new yy(2))));

    @Override // g94
    public final void a(Object obj, Object obj2) {
        wmb wmbVar = (wmb) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, wmbVar.a);
        k58Var.g(c, wmbVar.b);
    }
}

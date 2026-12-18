// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class eu7 {
    public final jkc a;
    public final skc b;
    public final rkc c;
    public final hpc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ew4 h;

    public eu7(jkc jkcVar, skc skcVar, rkc rkcVar) {
        this.a = jkcVar;
        this.b = skcVar;
        this.c = rkcVar;
        int i = jkcVar.b;
        ew4 ew4Var = jkcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(ew4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(ew4Var.t) ? new hpc() : null;
    }
}

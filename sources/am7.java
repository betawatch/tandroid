// default package

import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class am7 {
    public final n7c a;
    public final w7c b;
    public final v7c c;
    public final ecc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public dr4 h;

    public am7(n7c n7cVar, w7c w7cVar, v7c v7cVar) {
        this.a = n7cVar;
        this.b = w7cVar;
        this.c = v7cVar;
        int i = n7cVar.b;
        dr4 dr4Var = n7cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(dr4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(dr4Var.t) ? new ecc() : null;
    }
}

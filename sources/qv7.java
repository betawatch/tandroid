// default package

import j$.util.Objects;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class qv7 {
    public final nmc a;
    public final wmc b;
    public final vmc c;
    public final mrc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public ix4 h;

    public qv7(nmc nmcVar, wmc wmcVar, vmc vmcVar) {
        this.a = nmcVar;
        this.b = wmcVar;
        this.c = vmcVar;
        int i = nmcVar.b;
        ix4 ix4Var = nmcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(ix4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(ix4Var.t) ? new mrc() : null;
    }
}

// default package

import j$.util.Objects;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lo7 {
    public final xbc a;
    public final gcc b;
    public final fcc c;
    public final pgc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public is4 h;

    public lo7(xbc xbcVar, gcc gccVar, fcc fccVar) {
        this.a = xbcVar;
        this.b = gccVar;
        this.c = fccVar;
        int i = xbcVar.b;
        is4 is4Var = xbcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(is4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(is4Var.t) ? new pgc() : null;
    }
}

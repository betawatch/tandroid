// default package

import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class no7 {
    public final zbc a;
    public final icc b;
    public final hcc c;
    public final rgc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public is4 h;

    public no7(zbc zbcVar, icc iccVar, hcc hccVar) {
        this.a = zbcVar;
        this.b = iccVar;
        this.c = hccVar;
        int i = zbcVar.b;
        is4 is4Var = zbcVar.g;
        this.e = i == 2;
        this.f = Objects.equals(is4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(is4Var.t) ? new rgc() : null;
    }
}

// default package

import j$.util.Objects;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ck7 {
    public final q4c a;
    public final z4c b;
    public final y4c c;
    public final h9c d;
    public final boolean e;
    public final boolean f;
    public int g;
    public np4 h;

    public ck7(q4c q4cVar, z4c z4cVar, y4c y4cVar) {
        this.a = q4cVar;
        this.b = z4cVar;
        this.c = y4cVar;
        int i = q4cVar.b;
        np4 np4Var = q4cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(np4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(np4Var.t) ? new h9c() : null;
    }
}

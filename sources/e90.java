// default package

import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class e90 {
    public g90 a;
    public List b;
    public List c;
    public Boolean d;
    public u03 e;
    public List f;
    public int g;
    public byte h;

    public final f90 a() {
        g90 g90Var;
        if (this.h == 1 && (g90Var = this.a) != null) {
            return new f90(g90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        rmb.g(et2.n("Missing required properties:", sb));
        return null;
    }
}

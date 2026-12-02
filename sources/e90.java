// default package

import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

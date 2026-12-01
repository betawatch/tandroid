// default package

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
        qmb.g(et2.n("Missing required properties:", sb));
        return null;
    }
}

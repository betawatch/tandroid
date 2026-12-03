// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class r90 {
    public t90 a;
    public List b;
    public List c;
    public Boolean d;
    public n13 e;
    public List f;
    public int g;
    public byte h;

    public final s90 a() {
        t90 t90Var;
        if (this.h == 1 && (t90Var = this.a) != null) {
            return new s90(t90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        jnb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}

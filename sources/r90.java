// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        knb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}

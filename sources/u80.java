// default package

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u80 {
    public w80 a;
    public List b;
    public List c;
    public Boolean d;
    public b03 e;
    public List f;
    public int g;
    public byte h;

    public final v80 a() {
        w80 w80Var;
        if (this.h == 1 && (w80Var = this.a) != null) {
            return new v80(w80Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        llb.g(ls2.n("Missing required properties:", sb));
        return null;
    }
}

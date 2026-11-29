// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class u90 {
    public w90 a;
    public List b;
    public List c;
    public Boolean d;
    public w03 e;
    public List f;
    public int g;
    public byte h;

    public final v90 a() {
        w90 w90Var;
        if (this.h == 1 && (w90Var = this.a) != null) {
            return new v90(w90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }
}

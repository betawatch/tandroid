// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ca0 {
    public ea0 a;
    public List b;
    public List c;
    public Boolean d;
    public x13 e;
    public List f;
    public int g;
    public byte h;

    public final da0 a() {
        ea0 ea0Var;
        if (this.h == 1 && (ea0Var = this.a) != null) {
            return new da0(ea0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        bqb.d(lu2.n("Missing required properties:", sb));
        return null;
    }
}

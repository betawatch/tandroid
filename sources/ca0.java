// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ca0 {
    public ea0 a;
    public List b;
    public List c;
    public Boolean d;
    public v13 e;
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
        xpb.d(ku2.n("Missing required properties:", sb));
        return null;
    }
}

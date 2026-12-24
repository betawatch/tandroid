// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class da0 {
    public fa0 a;
    public List b;
    public List c;
    public Boolean d;
    public f23 e;
    public List f;
    public int g;
    public byte h;

    public final ea0 a() {
        fa0 fa0Var;
        if (this.h == 1 && (fa0Var = this.a) != null) {
            return new ea0(fa0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        cub.b(xu2.m("Missing required properties:", sb));
        return null;
    }
}

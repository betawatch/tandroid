// default package

import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class da0 {
    public fa0 a;
    public List b;
    public List c;
    public Boolean d;
    public h23 e;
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
        trb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}

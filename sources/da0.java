// default package

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        vrb.b(zu2.m("Missing required properties:", sb));
        return null;
    }
}

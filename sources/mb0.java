// default package

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mb0 {
    public ob0 a;
    public List b;
    public List c;
    public Boolean d;
    public h43 e;
    public List f;
    public int g;
    public byte h;

    public final nb0 a() {
        ob0 ob0Var;
        if (this.h == 1 && (ob0Var = this.a) != null) {
            return new nb0(ob0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        dld.b(sw2.o("Missing required properties:", sb));
        return null;
    }
}

// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mb0 {
    public ob0 a;
    public List b;
    public List c;
    public Boolean d;
    public g43 e;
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
        ujd.b(rw2.o("Missing required properties:", sb));
        return null;
    }
}

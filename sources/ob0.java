// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ob0 {
    public qb0 a;
    public List b;
    public List c;
    public Boolean d;
    public n43 e;
    public List f;
    public int g;
    public byte h;

    public final pb0 a() {
        qb0 qb0Var;
        if (this.h == 1 && (qb0Var = this.a) != null) {
            return new pb0(qb0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        qac.g(yw2.o("Missing required properties:", sb));
        return null;
    }
}

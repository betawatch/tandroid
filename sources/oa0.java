// default package

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class oa0 {
    public qa0 a;
    public List b;
    public List c;
    public Boolean d;
    public m33 e;
    public List f;
    public int g;
    public byte h;

    public final pa0 a() {
        qa0 qa0Var;
        if (this.h == 1 && (qa0Var = this.a) != null) {
            return new pa0(qa0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        wzb.b(xv2.o("Missing required properties:", sb));
        return null;
    }
}

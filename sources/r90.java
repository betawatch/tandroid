// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class r90 {
    public t90 a;
    public List b;
    public List c;
    public Boolean d;
    public n13 e;
    public List f;
    public int g;
    public byte h;

    public final s90 a() {
        t90 t90Var;
        if (this.h == 1 && (t90Var = this.a) != null) {
            return new s90(t90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        knb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}

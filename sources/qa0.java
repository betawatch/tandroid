// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qa0 {
    public sa0 a;
    public List b;
    public List c;
    public Boolean d;
    public yy2 e;
    public List f;
    public int g;
    public byte h;

    public final ra0 a() {
        sa0 sa0Var;
        if (this.h == 1 && (sa0Var = this.a) != null) {
            return new ra0(sa0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }
}

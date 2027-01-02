// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oa0 implements ry {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final pa0 a() {
        String str;
        ra0 ra0Var;
        bb0 bb0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (ra0Var = (ra0) this.d) != null && (bb0Var = (bb0) this.e) != null) {
            return new pa0(this.b, str, ra0Var, bb0Var, (cb0) this.f, (gb0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((ra0) this.d) == null) {
            sb.append(" app");
        }
        if (((bb0) this.e) == null) {
            sb.append(" device");
        }
        fce.b(sr2.o("Missing required properties:", sb));
        return null;
    }

    @Override // ry
    public final int b(c50 c50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            c50Var.a = ojf.b0(Math.min(((m64) this.f).l(), j), j);
        }
        return this.a;
    }

    @Override // ry
    public final bq5 e() {
        yq yqVar = new yq(4, (byte) 6);
        yy6 yy6Var = (yy6) this.e;
        String str = (String) yy6Var.c;
        if (str != null) {
            yqVar.N(1, str);
        }
        String str2 = (String) yy6Var.d;
        if (str2 != null) {
            yqVar.N(2, str2);
        }
        return yqVar.g(true);
    }

    @Override // ry
    public final void release() {
        ((m64) this.f).h1();
        this.a = (byte) 0;
    }

    @Override // ry
    public final void start() {
        m64 m64Var = (m64) this.f;
        ki0 d = ((gc3) this.g).d(((iv3) this.d).a);
        m64Var.B1();
        List singletonList = Collections.singletonList(d);
        m64Var.B1();
        m64Var.B1();
        m64Var.p1(-1, -9223372036854775807L, singletonList, true);
        m64Var.a();
        this.a = (byte) 1;
    }
}

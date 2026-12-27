// default package

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kb0 implements lz {
    public byte a;
    public long b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public final lb0 a() {
        String str;
        nb0 nb0Var;
        xb0 xb0Var;
        if (this.a == 1 && (str = (String) this.c) != null && (nb0Var = (nb0) this.d) != null && (xb0Var = (xb0) this.e) != null) {
            return new lb0(this.b, str, nb0Var, xb0Var, (yb0) this.f, (cc0) this.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.a & 1) == 0) {
            sb.append(" timestamp");
        }
        if (((String) this.c) == null) {
            sb.append(" type");
        }
        if (((nb0) this.d) == null) {
            sb.append(" app");
        }
        if (((xb0) this.e) == null) {
            sb.append(" device");
        }
        ujd.b(rw2.o("Missing required properties:", sb));
        return null;
    }

    @Override // lz
    public final int b(x50 x50Var) {
        if (this.a == 2) {
            long j = this.b / 1000;
            x50Var.a = ufe.b0(Math.min(((sd4) this.f).j(), j), j);
        }
        return this.a;
    }

    @Override // lz
    public final v06 e() {
        jr jrVar = new jr(4);
        fa7 fa7Var = (fa7) this.e;
        String str = (String) fa7Var.c;
        if (str != null) {
            jrVar.x(1, str);
        }
        String str2 = (String) fa7Var.d;
        if (str2 != null) {
            jrVar.x(2, str2);
        }
        return jrVar.e(true);
    }

    @Override // lz
    public final void release() {
        ((sd4) this.f).h1();
        this.a = (byte) 0;
    }

    @Override // lz
    public final void start() {
        sd4 sd4Var = (sd4) this.f;
        kj0 d = ((uh3) this.g).d(((k14) this.d).a);
        sd4Var.B1();
        List singletonList = Collections.singletonList(d);
        sd4Var.B1();
        sd4Var.B1();
        sd4Var.p1(-1, -9223372036854775807L, singletonList, true);
        sd4Var.d();
        this.a = (byte) 1;
    }
}

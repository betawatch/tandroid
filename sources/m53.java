// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m53 implements ub6 {
    public final /* synthetic */ q53 a;

    @Override // ub6
    public final void H(xb6 xb6Var, long j, long j2) {
        w18 w18Var = (w18) xb6Var;
        q53 q53Var = this.a;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        sb6 sb6Var = new sb6(rb6Var);
        q53Var.n.getClass();
        q53Var.r.C(sb6Var, w18Var.c);
        q53Var.N = ((Long) w18Var.f).longValue() - j;
        q53Var.z(true);
    }

    public final void a() {
        long j;
        q53 q53Var = this.a;
        synchronized (uqg.b) {
            j = uqg.c ? uqg.d : -9223372036854775807L;
        }
        q53Var.N = j;
        q53Var.z(true);
    }

    @Override // ub6
    public final vb6 h2(xb6 xb6Var, long j, long j2, IOException iOException, int i) {
        w18 w18Var = (w18) xb6Var;
        q53 q53Var = this.a;
        yq yqVar = q53Var.r;
        rb6 rb6Var = new rb6(w18Var.a, w18Var.b, j);
        wza wzaVar = w18Var.d;
        rb6Var.d = wzaVar.c;
        rb6Var.e = wzaVar.d;
        rb6Var.f = j2;
        rb6Var.g = wzaVar.b;
        yqVar.H(new sb6(rb6Var), w18Var.c, iOException, true);
        q53Var.n.getClass();
        q53Var.y(iOException);
        return yy6.y;
    }

    @Override // ub6
    public final void v(xb6 xb6Var, long j, long j2, boolean z) {
        this.a.x((w18) xb6Var, j, j2);
    }

    @Override // ub6
    public final void S(xb6 xb6Var, long j, long j2, int i) {
    }
}

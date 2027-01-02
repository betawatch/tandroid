// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fc3 implements e84 {
    public final /* synthetic */ byte a;
    public final Object b;

    public fc3() {
        this.a = (byte) 1;
        this.b = new ui7(kcb.E, 16);
    }

    @Override // e84
    public final e84 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (ui7) this.b;
        }
    }

    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        switch (this.a) {
            case 0:
                return ((ab3) f84Var).g(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((ui7) this.b).b(f84Var, y21Var);
        }
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((ui7) this.b).c(f84Var);
        }
    }

    @Override // e84
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((ui7) this.b).d(j, j2);
                break;
        }
    }

    @Override // e84
    public final List e() {
        switch (this.a) {
            case 0:
                sn4 sn4Var = xp5.b;
                return da9.e;
            default:
                return ((ui7) this.b).m;
        }
    }

    @Override // e84
    public final void f(g84 g84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p8f D1 = g84Var.D1(0, 3);
                g84Var.I1(new je0(-9223372036854775807L));
                g84Var.J0();
                wo4 wo4Var = (wo4) obj;
                vo4 a = wo4Var.a();
                a.s = ch7.n("text/x-unknown");
                a.k = wo4Var.t;
                dja.s(a, D1);
                break;
            default:
                ((ui7) obj).f(new dk8(g84Var, (byte) 15));
                break;
        }
    }

    @Override // e84
    public final void release() {
        byte b = this.a;
    }

    public fc3(wo4 wo4Var) {
        this.a = (byte) 0;
        this.b = wo4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}

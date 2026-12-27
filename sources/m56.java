// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m56 implements ii6 {
    public final /* synthetic */ n56 a;

    public m56(n56 n56Var) {
        this.a = n56Var;
    }

    @Override // ii6
    public final void a() {
        s56 s56Var = this.a.c;
        e eVar = s56Var.N1;
        if (eVar instanceof jx6) {
            jx6 jx6Var = (jx6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = s56Var.k1;
            wi6 wi6Var = new wi6(1, jx6Var.n);
            wi6Var.W = jx6Var.w0;
            wi6Var.l0(tL_chatInviteExported);
            jx6Var.presentFragment(wi6Var);
        } else {
            wi6 wi6Var2 = new wi6(1, s56Var.Z1);
            wi6Var2.l0(s56Var.k1);
            wi6Var2.W = new l56(this);
            s56Var.N1.presentFragment(wi6Var2);
        }
        s56Var.dismiss();
    }

    @Override // ii6
    public final void d() {
        s56 s56Var = this.a.c;
        e eVar = s56Var.N1;
        if (eVar instanceof jx6) {
            ((jx6) eVar).r0(s56Var.k1);
        } else {
            x4d x4dVar = new x4d();
            x4dVar.link = s56Var.k1.link;
            x4dVar.revoked = true;
            x4dVar.peer = kq7.w1(s56Var.a).n1(-s56Var.Z1);
            ConnectionsManager.getInstance(s56Var.a).sendRequest(x4dVar, new k56(this, (byte) 0));
        }
        s56Var.dismiss();
    }

    @Override // ii6
    public final void f() {
        s56 s56Var = this.a.c;
        e eVar = s56Var.N1;
        if (eVar instanceof jx6) {
            ((jx6) eVar).m0(s56Var.k1);
        } else {
            c4d c4dVar = new c4d();
            c4dVar.link = s56Var.k1.link;
            c4dVar.peer = kq7.w1(s56Var.a).n1(-s56Var.Z1);
            ConnectionsManager.getInstance(s56Var.a).sendRequest(c4dVar, new k56(this, (byte) 1));
        }
        s56Var.dismiss();
    }

    @Override // ii6
    public final void e() {
    }
}

// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k56 implements gi6 {
    public final /* synthetic */ l56 a;

    public k56(l56 l56Var) {
        this.a = l56Var;
    }

    @Override // gi6
    public final void a() {
        q56 q56Var = this.a.c;
        e eVar = q56Var.N1;
        if (eVar instanceof hx6) {
            hx6 hx6Var = (hx6) eVar;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = q56Var.k1;
            ui6 ui6Var = new ui6(1, hx6Var.n);
            ui6Var.W = hx6Var.w0;
            ui6Var.l0(tL_chatInviteExported);
            hx6Var.presentFragment(ui6Var);
        } else {
            ui6 ui6Var2 = new ui6(1, q56Var.Z1);
            ui6Var2.l0(q56Var.k1);
            ui6Var2.W = new j56(this);
            q56Var.N1.presentFragment(ui6Var2);
        }
        q56Var.dismiss();
    }

    @Override // gi6
    public final void d() {
        q56 q56Var = this.a.c;
        e eVar = q56Var.N1;
        if (eVar instanceof hx6) {
            ((hx6) eVar).r0(q56Var.k1);
        } else {
            p3d p3dVar = new p3d();
            p3dVar.link = q56Var.k1.link;
            p3dVar.revoked = true;
            p3dVar.peer = wp7.w1(q56Var.a).n1(-q56Var.Z1);
            ConnectionsManager.getInstance(q56Var.a).sendRequest(p3dVar, new i56(this, (byte) 0));
        }
        q56Var.dismiss();
    }

    @Override // gi6
    public final void f() {
        q56 q56Var = this.a.c;
        e eVar = q56Var.N1;
        if (eVar instanceof hx6) {
            ((hx6) eVar).m0(q56Var.k1);
        } else {
            u2d u2dVar = new u2d();
            u2dVar.link = q56Var.k1.link;
            u2dVar.peer = wp7.w1(q56Var.a).n1(-q56Var.Z1);
            ConnectionsManager.getInstance(q56Var.a).sendRequest(u2dVar, new i56(this, (byte) 1));
        }
        q56Var.dismiss();
    }

    @Override // gi6
    public final void e() {
    }
}

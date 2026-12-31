// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ea2 extends a06 {
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea2(Object obj, Context context, iqb iqbVar, Object obj2, byte b) {
        super(context, iqbVar);
        this.x = b;
        this.H = obj;
        this.y = obj2;
    }

    @Override // a06
    public final boolean a(final boolean z, yz5 yz5Var) {
        lqb lqbVar;
        int i;
        wue wueVar;
        byte b = this.x;
        Object obj = this.y;
        Object obj2 = this.H;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                ga2 ga2Var = (ga2) obj2;
                if (ga2Var.Z && (lqbVar = ga2Var.c0) != null && (i = lqbVar.invitesCount) != 0) {
                    String str = ga2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
                    wueVar = ((e) ga2Var).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, (Context) obj);
                    String M0 = rf6.M0(2131754157, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(rf6.G(i, str, new Object[0]));
                    alertDialog$Builder.j(rf6.M0(2131754159, null), new te(this) { // from class: da2
                        public final /* synthetic */ ea2 b;

                        {
                            this.b = this;
                        }

                        @Override // te
                        public final void q(bf bfVar2, int i2) {
                            byte b4 = b2;
                            boolean z2 = z;
                            ea2 ea2Var = this.b;
                            switch (b4) {
                                case 0:
                                    ea2Var.setJoinRequest(z2);
                                    ((ga2) ea2Var.H).a0 = true;
                                    break;
                                default:
                                    ea2Var.setJoinRequest(z2);
                                    ((ga2) ea2Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.g(rf6.M0(2131754158, null), new te(this) { // from class: da2
                        public final /* synthetic */ ea2 b;

                        {
                            this.b = this;
                        }

                        @Override // te
                        public final void q(bf bfVar2, int i2) {
                            byte b4 = b3;
                            boolean z2 = z;
                            ea2 ea2Var = this.b;
                            switch (b4) {
                                case 0:
                                    ea2Var.setJoinRequest(z2);
                                    ((ga2) ea2Var.H).a0 = true;
                                    break;
                                default:
                                    ea2Var.setJoinRequest(z2);
                                    ((ga2) ea2Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    ga2Var.showDialog(bfVar);
                    break;
                } else {
                    break;
                }
                break;
            default:
                wa2 wa2Var = (wa2) ((st) obj2).e;
                if (!wa2Var.T) {
                    wa2Var.T = true;
                    e(new sa2(this, yz5Var, (byte) 3), new gi(this, (iqb) obj, z, (Runnable) yz5Var, (byte) 11));
                    break;
                }
                break;
        }
        return true;
    }

    @Override // a06
    public final boolean b(boolean z, zz5 zz5Var) {
        switch (this.x) {
            case 1:
                wa2 wa2Var = (wa2) ((st) this.H).e;
                if (wa2Var.S) {
                    return false;
                }
                wa2Var.S = true;
                e(new sa2(this, zz5Var, (byte) 3), new gi(this, (iqb) this.y, z, (Runnable) zz5Var, (byte) 10));
                return true;
            default:
                return super.b(z, zz5Var);
        }
    }

    public final void e(sa2 sa2Var, Runnable runnable) {
        wa2 wa2Var = (wa2) ((st) this.H).e;
        if (gd2.T(wa2Var.f)) {
            runnable.run();
        } else {
            wa2Var.getMessagesController().R(wa2Var.getParentActivity(), ((iqb) this.y).id, wa2Var, new y72((Object) this, (Object) runnable, (byte) 4), sa2Var);
        }
    }
}

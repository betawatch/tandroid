// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k92 extends yx5 {
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k92(Object obj, Context context, jlb jlbVar, Object obj2, byte b) {
        super(context, jlbVar);
        this.x = b;
        this.H = obj;
        this.y = obj2;
    }

    @Override // yx5
    public final boolean a(final boolean z, wx5 wx5Var) {
        nlb nlbVar;
        int i;
        ave aveVar;
        byte b = this.x;
        Object obj = this.y;
        Object obj2 = this.H;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                m92 m92Var = (m92) obj2;
                if (m92Var.Z && (nlbVar = m92Var.c0) != null && (i = nlbVar.invitesCount) != 0) {
                    String str = m92Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
                    aveVar = ((e) m92Var).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, (Context) obj);
                    String M0 = md6.M0(2131754157, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = pm.X2(md6.G(i, str, new Object[0]));
                    alertDialog$Builder.j(md6.M0(2131754159, null), new te(this) { // from class: j92
                        public final /* synthetic */ k92 b;

                        {
                            this.b = this;
                        }

                        @Override // te
                        public final void r(bf bfVar2, int i2) {
                            byte b4 = b2;
                            boolean z2 = z;
                            k92 k92Var = this.b;
                            switch (b4) {
                                case 0:
                                    k92Var.setJoinRequest(z2);
                                    ((m92) k92Var.H).a0 = true;
                                    break;
                                default:
                                    k92Var.setJoinRequest(z2);
                                    ((m92) k92Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.g(md6.M0(2131754158, null), new te(this) { // from class: j92
                        public final /* synthetic */ k92 b;

                        {
                            this.b = this;
                        }

                        @Override // te
                        public final void r(bf bfVar2, int i2) {
                            byte b4 = b3;
                            boolean z2 = z;
                            k92 k92Var = this.b;
                            switch (b4) {
                                case 0:
                                    k92Var.setJoinRequest(z2);
                                    ((m92) k92Var.H).a0 = true;
                                    break;
                                default:
                                    k92Var.setJoinRequest(z2);
                                    ((m92) k92Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    m92Var.showDialog(bfVar);
                    break;
                } else {
                    break;
                }
                break;
            default:
                ba2 ba2Var = (ba2) ((st) obj2).e;
                if (!ba2Var.T) {
                    ba2Var.T = true;
                    e(new x92(this, wx5Var, (byte) 3), new hi(this, (jlb) obj, z, (Runnable) wx5Var, (byte) 11));
                    break;
                }
                break;
        }
        return true;
    }

    @Override // yx5
    public final boolean b(boolean z, xx5 xx5Var) {
        switch (this.x) {
            case 1:
                ba2 ba2Var = (ba2) ((st) this.H).e;
                if (ba2Var.S) {
                    return false;
                }
                ba2Var.S = true;
                e(new x92(this, xx5Var, (byte) 3), new hi(this, (jlb) this.y, z, (Runnable) xx5Var, (byte) 10));
                return true;
            default:
                return super.b(z, xx5Var);
        }
    }

    public final void e(x92 x92Var, Runnable runnable) {
        ba2 ba2Var = (ba2) ((st) this.H).e;
        if (lc2.T(ba2Var.f)) {
            runnable.run();
        } else {
            ba2Var.getMessagesController().R(ba2Var.getParentActivity(), ((jlb) this.y).id, ba2Var, new i72((Object) this, (Object) runnable, (byte) 4), x92Var);
        }
    }
}

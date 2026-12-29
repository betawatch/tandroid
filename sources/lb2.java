// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lb2 extends l36 {
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lb2(Object obj, Context context, bxb bxbVar, Object obj2, byte b) {
        super(context, bxbVar);
        this.x = b;
        this.H = obj;
        this.y = obj2;
    }

    @Override // l36
    public final boolean a(final boolean z, j36 j36Var) {
        dxb dxbVar;
        int i;
        ule uleVar;
        byte b = this.x;
        Object obj = this.y;
        Object obj2 = this.H;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                ob2 ob2Var = (ob2) obj2;
                if (ob2Var.Z && (dxbVar = ob2Var.c0) != null && (i = dxbVar.invitesCount) != 0) {
                    String str = ob2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
                    uleVar = ((e) ob2Var).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, (Context) obj);
                    String M0 = fj6.M0(2131754157, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(fj6.G(i, str, new Object[0]));
                    alertDialog$Builder.j(fj6.M0(2131754159, null), new re(this) { // from class: kb2
                        public final /* synthetic */ lb2 b;

                        {
                            this.b = this;
                        }

                        @Override // re
                        public final void u(ze zeVar2, int i2) {
                            byte b4 = b2;
                            boolean z2 = z;
                            lb2 lb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    lb2Var.setJoinRequest(z2);
                                    ((ob2) lb2Var.H).a0 = true;
                                    break;
                                default:
                                    lb2Var.setJoinRequest(z2);
                                    ((ob2) lb2Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.g(fj6.M0(2131754158, null), new re(this) { // from class: kb2
                        public final /* synthetic */ lb2 b;

                        {
                            this.b = this;
                        }

                        @Override // re
                        public final void u(ze zeVar2, int i2) {
                            byte b4 = b3;
                            boolean z2 = z;
                            lb2 lb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    lb2Var.setJoinRequest(z2);
                                    ((ob2) lb2Var.H).a0 = true;
                                    break;
                                default:
                                    lb2Var.setJoinRequest(z2);
                                    ((ob2) lb2Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    ob2Var.showDialog(zeVar);
                    break;
                } else {
                    break;
                }
                break;
            default:
                ec2 ec2Var = (ec2) ((n82) obj2).e;
                if (!ec2Var.T) {
                    ec2Var.T = true;
                    e(new ac2(this, j36Var, (byte) 3), new di(this, (bxb) obj, z, (Runnable) j36Var, (byte) 11));
                    break;
                }
                break;
        }
        return true;
    }

    @Override // l36
    public final boolean b(boolean z, k36 k36Var) {
        switch (this.x) {
            case 1:
                ec2 ec2Var = (ec2) ((n82) this.H).e;
                if (ec2Var.S) {
                    return false;
                }
                ec2Var.S = true;
                e(new ac2(this, k36Var, (byte) 3), new di(this, (bxb) this.y, z, (Runnable) k36Var, (byte) 10));
                return true;
            default:
                return super.b(z, k36Var);
        }
    }

    public final void e(ac2 ac2Var, Runnable runnable) {
        ec2 ec2Var = (ec2) ((n82) this.H).e;
        if (qe2.T(ec2Var.f)) {
            runnable.run();
        } else {
            ec2Var.getMessagesController().R(ec2Var.getParentActivity(), ((bxb) this.y).id, ec2Var, new f92((Object) this, (Object) runnable, (byte) 4), ac2Var);
        }
    }
}

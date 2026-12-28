// default package

import android.content.Context;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kb2 extends k36 {
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kb2(Object obj, Context context, tub tubVar, Object obj2, byte b) {
        super(context, tubVar);
        this.x = b;
        this.H = obj;
        this.y = obj2;
    }

    @Override // k36
    public final boolean a(final boolean z, i36 i36Var) {
        vub vubVar;
        int i;
        wie wieVar;
        byte b = this.x;
        Object obj = this.y;
        Object obj2 = this.H;
        final byte b2 = 0;
        final byte b3 = 1;
        switch (b) {
            case 0:
                nb2 nb2Var = (nb2) obj2;
                if (nb2Var.Z && (vubVar = nb2Var.c0) != null && (i = vubVar.invitesCount) != 0) {
                    String str = nb2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
                    wieVar = ((e) nb2Var).resourceProvider;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, (Context) obj);
                    String M0 = ki6.M0(2131754157, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = nm.X2(ki6.G(i, str, new Object[0]));
                    alertDialog$Builder.j(ki6.M0(2131754159, null), new re(this) { // from class: jb2
                        public final /* synthetic */ kb2 b;

                        {
                            this.b = this;
                        }

                        @Override // re
                        public final void u(ze zeVar2, int i2) {
                            byte b4 = b2;
                            boolean z2 = z;
                            kb2 kb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    kb2Var.setJoinRequest(z2);
                                    ((nb2) kb2Var.H).a0 = true;
                                    break;
                                default:
                                    kb2Var.setJoinRequest(z2);
                                    ((nb2) kb2Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    alertDialog$Builder.g(ki6.M0(2131754158, null), new re(this) { // from class: jb2
                        public final /* synthetic */ kb2 b;

                        {
                            this.b = this;
                        }

                        @Override // re
                        public final void u(ze zeVar2, int i2) {
                            byte b4 = b3;
                            boolean z2 = z;
                            kb2 kb2Var = this.b;
                            switch (b4) {
                                case 0:
                                    kb2Var.setJoinRequest(z2);
                                    ((nb2) kb2Var.H).a0 = true;
                                    break;
                                default:
                                    kb2Var.setJoinRequest(z2);
                                    ((nb2) kb2Var.H).a0 = false;
                                    break;
                            }
                        }
                    });
                    nb2Var.showDialog(zeVar);
                    break;
                } else {
                    break;
                }
                break;
            default:
                dc2 dc2Var = (dc2) ((m82) obj2).e;
                if (!dc2Var.T) {
                    dc2Var.T = true;
                    e(new zb2(this, i36Var, (byte) 3), new di(this, (tub) obj, z, (Runnable) i36Var, (byte) 11));
                    break;
                }
                break;
        }
        return true;
    }

    @Override // k36
    public final boolean b(boolean z, j36 j36Var) {
        switch (this.x) {
            case 1:
                dc2 dc2Var = (dc2) ((m82) this.H).e;
                if (dc2Var.S) {
                    return false;
                }
                dc2Var.S = true;
                e(new zb2(this, j36Var, (byte) 3), new di(this, (tub) this.y, z, (Runnable) j36Var, (byte) 10));
                return true;
            default:
                return super.b(z, j36Var);
        }
    }

    public final void e(zb2 zb2Var, Runnable runnable) {
        dc2 dc2Var = (dc2) ((m82) this.H).e;
        if (pe2.T(dc2Var.f)) {
            runnable.run();
        } else {
            dc2Var.getMessagesController().R(dc2Var.getParentActivity(), ((tub) this.y).id, dc2Var, new e92((Object) this, (Object) runnable, (byte) 4), zb2Var);
        }
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class qb2 extends x26 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ ub2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(ub2 ub2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ub2Var;
        this.x = context2;
    }

    @Override // x26
    public final boolean a(final boolean z, v26 v26Var) {
        TLRPC.ChatFull chatFull;
        int i;
        rxb rxbVar;
        ub2 ub2Var = this.y;
        final byte b = 1;
        if (!ub2Var.W || (chatFull = ub2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = ub2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        rxbVar = ((e) ub2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rxbVar, context);
        String M0 = fi6.M0(2131754189, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(fi6.G(i, str, new Object[0]));
        alertDialog$Builder.j(fi6.M0(2131754191, null), new vd(this) { // from class: pb2
            public final /* synthetic */ qb2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                qb2 qb2Var = this.b;
                switch (b3) {
                    case 0:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = true;
                        break;
                    default:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(fi6.M0(2131754190, null), new vd(this) { // from class: pb2
            public final /* synthetic */ qb2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void o(de deVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                qb2 qb2Var = this.b;
                switch (b3) {
                    case 0:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = true;
                        break;
                    default:
                        qb2Var.setJoinRequest(z2);
                        qb2Var.y.X = false;
                        break;
                }
            }
        });
        ub2Var.showDialog(deVar);
        return false;
    }
}

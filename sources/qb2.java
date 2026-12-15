// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qb2 extends c36 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ ub2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb2(ub2 ub2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ub2Var;
        this.x = context2;
    }

    @Override // c36
    public final boolean a(final boolean z, a36 a36Var) {
        TLRPC.ChatFull chatFull;
        int i;
        cyb cybVar;
        ub2 ub2Var = this.y;
        final byte b = 1;
        if (!ub2Var.W || (chatFull = ub2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = ub2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        cybVar = ((e) ub2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cybVar, context);
        String M0 = ki6.M0(2131754189, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(ki6.G(i, str, new Object[0]));
        alertDialog$Builder.j(ki6.M0(2131754191, null), new vd(this) { // from class: pb2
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
        alertDialog$Builder.g(ki6.M0(2131754190, null), new vd(this) { // from class: pb2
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

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class td2 extends m96 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ xd2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td2(xd2 xd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = xd2Var;
        this.x = context2;
    }

    @Override // m96
    public final boolean a(final boolean z, k96 k96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        z6c z6cVar;
        xd2 xd2Var = this.y;
        final byte b = 1;
        if (!xd2Var.Z || (chatFull = xd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = xd2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        z6cVar = ((e) xd2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        String M0 = uo6.M0(2131754157, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(uo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(uo6.M0(2131754159, null), new we(this) { // from class: sd2
            public final /* synthetic */ td2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                td2 td2Var = this.b;
                switch (b3) {
                    case 0:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = true;
                        break;
                    default:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(uo6.M0(2131754158, null), new we(this) { // from class: sd2
            public final /* synthetic */ td2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                td2 td2Var = this.b;
                switch (b3) {
                    case 0:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = true;
                        break;
                    default:
                        td2Var.setJoinRequest(z2);
                        td2Var.y.a0 = false;
                        break;
                }
            }
        });
        xd2Var.showDialog(efVar);
        return false;
    }
}

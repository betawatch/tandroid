// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ud2 extends p96 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ yd2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ud2(yd2 yd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = yd2Var;
        this.x = context2;
    }

    @Override // p96
    public final boolean a(final boolean z, n96 n96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        h8c h8cVar;
        yd2 yd2Var = this.y;
        final byte b = 1;
        if (!yd2Var.Z || (chatFull = yd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = yd2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        h8cVar = ((e) yd2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(2131754157, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = cn.W2(xo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(xo6.M0(2131754159, null), new we(this) { // from class: td2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                ud2 ud2Var = this.b;
                switch (b3) {
                    case 0:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = true;
                        break;
                    default:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(xo6.M0(2131754158, null), new we(this) { // from class: td2
            public final /* synthetic */ ud2 b;

            {
                this.b = this;
            }

            @Override // we
            public final void y(ef efVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                ud2 ud2Var = this.b;
                switch (b3) {
                    case 0:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = true;
                        break;
                    default:
                        ud2Var.setJoinRequest(z2);
                        ud2Var.y.a0 = false;
                        break;
                }
            }
        });
        yd2Var.showDialog(efVar);
        return false;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sa2 extends qz5 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ wa2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa2(wa2 wa2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = wa2Var;
        this.x = context2;
    }

    @Override // qz5
    public final boolean a(final boolean z, oz5 oz5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        ysb ysbVar;
        wa2 wa2Var = this.y;
        final byte b = 1;
        if (!wa2Var.W || (chatFull = wa2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = wa2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        ysbVar = ((e) wa2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, context);
        String M0 = ve6.M0(2131754189, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(ve6.G(i, str, new Object[0]));
        alertDialog$Builder.j(ve6.M0(2131754191, null), new ed(this) { // from class: ra2
            public final /* synthetic */ sa2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void r(hd hdVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                sa2 sa2Var = this.b;
                switch (b3) {
                    case 0:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = true;
                        break;
                    default:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(ve6.M0(2131754190, null), new ed(this) { // from class: ra2
            public final /* synthetic */ sa2 b;

            {
                this.b = this;
            }

            @Override // ed
            public final void r(hd hdVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                sa2 sa2Var = this.b;
                switch (b3) {
                    case 0:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = true;
                        break;
                    default:
                        sa2Var.setJoinRequest(z2);
                        sa2Var.y.X = false;
                        break;
                }
            }
        });
        wa2Var.showDialog(hdVar);
        return false;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ua2 extends jy5 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ ya2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua2(ya2 ya2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ya2Var;
        this.x = context2;
    }

    @Override // jy5
    public final boolean a(final boolean z, hy5 hy5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        wqb wqbVar;
        ya2 ya2Var = this.y;
        final byte b = 1;
        if (!ya2Var.W || (chatFull = ya2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = ya2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        wqbVar = ((e) ya2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, context);
        String M0 = nd6.M0(2131754165, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(nd6.G(i, str, new Object[0]));
        alertDialog$Builder.j(nd6.M0(2131754167, null), new fe(this) { // from class: ta2
            public final /* synthetic */ ua2 b;

            {
                this.b = this;
            }

            @Override // fe
            public final void v(ie ieVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                ua2 ua2Var = this.b;
                switch (b3) {
                    case 0:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = true;
                        break;
                    default:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(nd6.M0(2131754166, null), new fe(this) { // from class: ta2
            public final /* synthetic */ ua2 b;

            {
                this.b = this;
            }

            @Override // fe
            public final void v(ie ieVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                ua2 ua2Var = this.b;
                switch (b3) {
                    case 0:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = true;
                        break;
                    default:
                        ua2Var.setJoinRequest(z2);
                        ua2Var.y.X = false;
                        break;
                }
            }
        });
        ya2Var.showDialog(ieVar);
        return false;
    }
}

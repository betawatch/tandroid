// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pb2 extends d26 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ tb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb2(tb2 tb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = tb2Var;
        this.x = context2;
    }

    @Override // d26
    public final boolean a(final boolean z, b26 b26Var) {
        TLRPC.ChatFull chatFull;
        int i;
        iwb iwbVar;
        tb2 tb2Var = this.y;
        final byte b = 1;
        if (!tb2Var.W || (chatFull = tb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = tb2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        iwbVar = ((e) tb2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, context);
        String M0 = kh6.M0(2131754189, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.G(i, str, new Object[0]));
        alertDialog$Builder.j(kh6.M0(2131754191, null), new vd(this) { // from class: ob2
            public final /* synthetic */ pb2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void m(de deVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                pb2 pb2Var = this.b;
                switch (b3) {
                    case 0:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = true;
                        break;
                    default:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(kh6.M0(2131754190, null), new vd(this) { // from class: ob2
            public final /* synthetic */ pb2 b;

            {
                this.b = this;
            }

            @Override // vd
            public final void m(de deVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                pb2 pb2Var = this.b;
                switch (b3) {
                    case 0:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = true;
                        break;
                    default:
                        pb2Var.setJoinRequest(z2);
                        pb2Var.y.X = false;
                        break;
                }
            }
        });
        tb2Var.showDialog(deVar);
        return false;
    }
}

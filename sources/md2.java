// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class md2 extends f96 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ pd2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md2(pd2 pd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = pd2Var;
        this.x = context2;
    }

    @Override // f96
    public final boolean a(final boolean z, d96 d96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        bqd bqdVar;
        pd2 pd2Var = this.y;
        final byte b = 1;
        if (!pd2Var.Z || (chatFull = pd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = pd2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        bqdVar = ((e) pd2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        String M0 = oo6.M0(2131754157, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(oo6.M0(2131754159, null), new ve(this) { // from class: ld2
            public final /* synthetic */ md2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                md2 md2Var = this.b;
                switch (b3) {
                    case 0:
                        md2Var.setJoinRequest(z2);
                        md2Var.y.a0 = true;
                        break;
                    default:
                        md2Var.setJoinRequest(z2);
                        md2Var.y.a0 = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(oo6.M0(2131754158, null), new ve(this) { // from class: ld2
            public final /* synthetic */ md2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                md2 md2Var = this.b;
                switch (b3) {
                    case 0:
                        md2Var.setJoinRequest(z2);
                        md2Var.y.a0 = true;
                        break;
                    default:
                        md2Var.setJoinRequest(z2);
                        md2Var.y.a0 = false;
                        break;
                }
            }
        });
        pd2Var.showDialog(dfVar);
        return false;
    }
}

// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nb2 extends b26 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ rb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb2(rb2 rb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = rb2Var;
        this.x = context2;
    }

    @Override // b26
    public final boolean a(final boolean z, z16 z16Var) {
        TLRPC.ChatFull chatFull;
        int i;
        ewb ewbVar;
        rb2 rb2Var = this.y;
        final byte b = 1;
        if (!rb2Var.W || (chatFull = rb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = rb2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        ewbVar = ((e) rb2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ewbVar, context);
        String M0 = jh6.M0(2131754189, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = am.V2(jh6.G(i, str, new Object[0]));
        alertDialog$Builder.j(jh6.M0(2131754191, null), new ud(this) { // from class: mb2
            public final /* synthetic */ nb2 b;

            {
                this.b = this;
            }

            @Override // ud
            public final void p(ce ceVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                nb2 nb2Var = this.b;
                switch (b3) {
                    case 0:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = true;
                        break;
                    default:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(jh6.M0(2131754190, null), new ud(this) { // from class: mb2
            public final /* synthetic */ nb2 b;

            {
                this.b = this;
            }

            @Override // ud
            public final void p(ce ceVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                nb2 nb2Var = this.b;
                switch (b3) {
                    case 0:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = true;
                        break;
                    default:
                        nb2Var.setJoinRequest(z2);
                        nb2Var.y.X = false;
                        break;
                }
            }
        });
        rb2Var.showDialog(ceVar);
        return false;
    }
}

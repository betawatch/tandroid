// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nd2 extends h96 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ qd2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd2(qd2 qd2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = qd2Var;
        this.x = context2;
    }

    @Override // h96
    public final boolean a(final boolean z, f96 f96Var) {
        TLRPC.ChatFull chatFull;
        int i;
        krd krdVar;
        qd2 qd2Var = this.y;
        final byte b = 1;
        if (!qd2Var.Z || (chatFull = qd2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = qd2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        krdVar = ((e) qd2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        String M0 = qo6.M0(2131754157, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(qo6.G(i, str, new Object[0]));
        alertDialog$Builder.j(qo6.M0(2131754159, null), new ve(this) { // from class: md2
            public final /* synthetic */ nd2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                nd2 nd2Var = this.b;
                switch (b3) {
                    case 0:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = true;
                        break;
                    default:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(qo6.M0(2131754158, null), new ve(this) { // from class: md2
            public final /* synthetic */ nd2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                nd2 nd2Var = this.b;
                switch (b3) {
                    case 0:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = true;
                        break;
                    default:
                        nd2Var.setJoinRequest(z2);
                        nd2Var.y.a0 = false;
                        break;
                }
            }
        });
        qd2Var.showDialog(dfVar);
        return false;
    }
}

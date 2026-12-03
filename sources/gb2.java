// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gb2 extends l06 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ kb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb2(kb2 kb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = kb2Var;
        this.x = context2;
    }

    @Override // l06
    public final boolean a(final boolean z, j06 j06Var) {
        TLRPC.ChatFull chatFull;
        int i;
        stb stbVar;
        kb2 kb2Var = this.y;
        final byte b = 1;
        if (!kb2Var.W || (chatFull = kb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = kb2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        stbVar = ((e) kb2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = qf6.M0(2131754189, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(qf6.G(i, str, new Object[0]));
        alertDialog$Builder.j(qf6.M0(2131754191, null), new nd(this) { // from class: fb2
            public final /* synthetic */ gb2 b;

            {
                this.b = this;
            }

            @Override // nd
            public final void n(qd qdVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                gb2 gb2Var = this.b;
                switch (b3) {
                    case 0:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = true;
                        break;
                    default:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(qf6.M0(2131754190, null), new nd(this) { // from class: fb2
            public final /* synthetic */ gb2 b;

            {
                this.b = this;
            }

            @Override // nd
            public final void n(qd qdVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                gb2 gb2Var = this.b;
                switch (b3) {
                    case 0:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = true;
                        break;
                    default:
                        gb2Var.setJoinRequest(z2);
                        gb2Var.y.X = false;
                        break;
                }
            }
        });
        kb2Var.showDialog(qdVar);
        return false;
    }
}

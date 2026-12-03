// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fb2 extends k06 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ jb2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb2(jb2 jb2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = jb2Var;
        this.x = context2;
    }

    @Override // k06
    public final boolean a(final boolean z, i06 i06Var) {
        TLRPC.ChatFull chatFull;
        int i;
        stb stbVar;
        jb2 jb2Var = this.y;
        final byte b = 1;
        if (!jb2Var.W || (chatFull = jb2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = jb2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        stbVar = ((e) jb2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, context);
        String M0 = pf6.M0(2131754189, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = ol.T2(pf6.G(i, str, new Object[0]));
        alertDialog$Builder.j(pf6.M0(2131754191, null), new md(this) { // from class: eb2
            public final /* synthetic */ fb2 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                fb2 fb2Var = this.b;
                switch (b3) {
                    case 0:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = true;
                        break;
                    default:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(pf6.M0(2131754190, null), new md(this) { // from class: eb2
            public final /* synthetic */ fb2 b;

            {
                this.b = this;
            }

            @Override // md
            public final void n(pd pdVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                fb2 fb2Var = this.b;
                switch (b3) {
                    case 0:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = true;
                        break;
                    default:
                        fb2Var.setJoinRequest(z2);
                        fb2Var.y.X = false;
                        break;
                }
            }
        });
        jb2Var.showDialog(pdVar);
        return false;
    }
}

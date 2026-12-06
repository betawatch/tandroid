// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kb2 extends z06 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ ob2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb2(ob2 ob2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ob2Var;
        this.x = context2;
    }

    @Override // z06
    public final boolean a(final boolean z, x06 x06Var) {
        TLRPC.ChatFull chatFull;
        int i;
        nvb nvbVar;
        ob2 ob2Var = this.y;
        final byte b = 1;
        if (!ob2Var.W || (chatFull = ob2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = ob2Var.b0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        nvbVar = ((e) ob2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        String M0 = fg6.M0(2131754189, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = ul.U2(fg6.G(i, str, new Object[0]));
        alertDialog$Builder.j(fg6.M0(2131754191, null), new td(this) { // from class: jb2
            public final /* synthetic */ kb2 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                kb2 kb2Var = this.b;
                switch (b3) {
                    case 0:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = true;
                        break;
                    default:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(fg6.M0(2131754190, null), new td(this) { // from class: jb2
            public final /* synthetic */ kb2 b;

            {
                this.b = this;
            }

            @Override // td
            public final void r(wd wdVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                kb2 kb2Var = this.b;
                switch (b3) {
                    case 0:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = true;
                        break;
                    default:
                        kb2Var.setJoinRequest(z2);
                        kb2Var.y.X = false;
                        break;
                }
            }
        });
        ob2Var.showDialog(wdVar);
        return false;
    }
}

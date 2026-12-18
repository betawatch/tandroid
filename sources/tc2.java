// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tc2 extends h86 {
    public final /* synthetic */ Context x;
    public final /* synthetic */ xc2 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc2(xc2 xc2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = xc2Var;
        this.x = context2;
    }

    @Override // h86
    public final boolean a(final boolean z, f86 f86Var) {
        TLRPC.ChatFull chatFull;
        int i;
        f6c f6cVar;
        xc2 xc2Var = this.y;
        final byte b = 1;
        if (!xc2Var.Z || (chatFull = xc2Var.c0) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        String str = xc2Var.e0 ? z ? "ApproveNewMembersEnableForLinksChannel" : "ApproveNewMembersDisableForLinksChannel" : z ? "ApproveNewMembersEnableForLinks" : "ApproveNewMembersDisableForLinks";
        Context context = this.x;
        f6cVar = ((e) xc2Var).resourceProvider;
        final byte b2 = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        String M0 = on6.M0(2131754189, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.G(i, str, new Object[0]));
        alertDialog$Builder.j(on6.M0(2131754191, null), new wd(this) { // from class: sc2
            public final /* synthetic */ tc2 b;

            {
                this.b = this;
            }

            @Override // wd
            public final void p(ee eeVar2, int i2) {
                byte b3 = b2;
                boolean z2 = z;
                tc2 tc2Var = this.b;
                switch (b3) {
                    case 0:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = true;
                        break;
                    default:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = false;
                        break;
                }
            }
        });
        alertDialog$Builder.g(on6.M0(2131754190, null), new wd(this) { // from class: sc2
            public final /* synthetic */ tc2 b;

            {
                this.b = this;
            }

            @Override // wd
            public final void p(ee eeVar2, int i2) {
                byte b3 = b;
                boolean z2 = z;
                tc2 tc2Var = this.b;
                switch (b3) {
                    case 0:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = true;
                        break;
                    default:
                        tc2Var.setJoinRequest(z2);
                        tc2Var.y.a0 = false;
                        break;
                }
            }
        });
        xc2Var.showDialog(eeVar);
        return false;
    }
}

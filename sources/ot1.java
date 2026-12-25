// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ot1 extends cc2 {
    public final /* synthetic */ wx1 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ot1(wx1 wx1Var, Context context, wx1 wx1Var2, boolean z, z6c z6cVar) {
        super(context, wx1Var2, z, z6cVar);
        this.E0 = wx1Var;
    }

    @Override // cc2
    public final boolean a() {
        boolean z;
        wx1 wx1Var = this.E0;
        if (wx1Var.xb || wx1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) wx1Var).inBubbleMode;
        if (z || wx1Var.o0 == null || wx1Var.L3) {
            return false;
        }
        return (!wx1Var.r8() || wx1Var.B4) && !lvc.B(wx1Var.f);
    }

    @Override // cc2
    public final boolean d() {
        wx1 wx1Var = this.E0;
        TLRPC.User user = wx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            wx1Var.showDialog(new ot2(wx1Var, wx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = wx1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        wx1Var.showDialog(new ot2(wx1Var, wx1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // cc2
    public final void f() {
        wx1 wx1Var = this.E0;
        wx1Var.Ja(wx1Var.q8() ? "" : null);
    }

    @Override // cc2
    public final boolean o() {
        return this.E0.k4 == 3;
    }
}

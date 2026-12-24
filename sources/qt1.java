// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qt1 extends ec2 {
    public final /* synthetic */ yx1 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt1(yx1 yx1Var, Context context, yx1 yx1Var2, boolean z, h8c h8cVar) {
        super(context, yx1Var2, z, h8cVar);
        this.E0 = yx1Var;
    }

    @Override // ec2
    public final boolean a() {
        boolean z;
        yx1 yx1Var = this.E0;
        if (yx1Var.xb || yx1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) yx1Var).inBubbleMode;
        if (z || yx1Var.o0 == null || yx1Var.L3) {
            return false;
        }
        return (!yx1Var.q8() || yx1Var.B4) && !uwc.B(yx1Var.f);
    }

    @Override // ec2
    public final boolean d() {
        yx1 yx1Var = this.E0;
        TLRPC.User user = yx1Var.f;
        if (user != null && user.linked_community_id != 0) {
            yx1Var.showDialog(new qt2(yx1Var, yx1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = yx1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        yx1Var.showDialog(new qt2(yx1Var, yx1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // ec2
    public final void f() {
        yx1 yx1Var = this.E0;
        yx1Var.Ia(yx1Var.p8() ? "" : null);
    }

    @Override // ec2
    public final boolean o() {
        return this.E0.k4 == 3;
    }
}

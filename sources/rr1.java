// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rr1 extends t92 {
    public final /* synthetic */ bw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr1(bw1 bw1Var, Context context, bw1 bw1Var2, boolean z, rtb rtbVar) {
        super(context, bw1Var2, z, rtbVar);
        this.B0 = bw1Var;
    }

    @Override // t92
    public final boolean a() {
        boolean z;
        bw1 bw1Var = this.B0;
        if (bw1Var.ob || bw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) bw1Var).inBubbleMode;
        if (z || bw1Var.k0 == null || bw1Var.H3) {
            return false;
        }
        return !bw1Var.j8() || bw1Var.x4;
    }

    @Override // t92
    public final boolean d() {
        bw1 bw1Var = this.B0;
        TLRPC.User user = bw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            bw1Var.showDialog(new nq2(bw1Var, bw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = bw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        bw1Var.showDialog(new nq2(bw1Var, bw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // t92
    public final void f() {
        bw1 bw1Var = this.B0;
        bw1Var.Ba(bw1Var.i8() ? "" : null);
    }

    @Override // t92
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}

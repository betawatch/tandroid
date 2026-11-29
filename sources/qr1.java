// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qr1 extends i92 {
    public final /* synthetic */ zv1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr1(zv1 zv1Var, Context context, zv1 zv1Var2, boolean z, wqb wqbVar) {
        super(context, zv1Var2, z, wqbVar);
        this.B0 = zv1Var;
    }

    @Override // i92
    public final boolean a() {
        boolean z;
        zv1 zv1Var = this.B0;
        if (zv1Var.nb || zv1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) zv1Var).inBubbleMode;
        if (z || zv1Var.k0 == null || zv1Var.H3) {
            return false;
        }
        return !zv1Var.k8() || zv1Var.x4;
    }

    @Override // i92
    public final boolean d() {
        zv1 zv1Var = this.B0;
        TLRPC.User user = zv1Var.f;
        if (user != null && user.linked_community_id != 0) {
            zv1Var.showDialog(new dq2(zv1Var, zv1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        zv1Var.showDialog(new dq2(zv1Var, zv1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // i92
    public final void f() {
        zv1 zv1Var = this.B0;
        zv1Var.Ca(zv1Var.j8() ? "" : null);
    }

    @Override // i92
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}

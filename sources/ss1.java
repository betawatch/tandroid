// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ss1 extends db2 {
    public final /* synthetic */ zw1 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss1(zw1 zw1Var, Context context, zw1 zw1Var2, boolean z, f6c f6cVar) {
        super(context, zw1Var2, z, f6cVar);
        this.E0 = zw1Var;
    }

    @Override // db2
    public final boolean a() {
        boolean z;
        zw1 zw1Var = this.E0;
        if (zw1Var.vb || zw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) zw1Var).inBubbleMode;
        if (z || zw1Var.n0 == null || zw1Var.K3) {
            return false;
        }
        return (!zw1Var.n8() || zw1Var.A4) && !muc.B(zw1Var.f);
    }

    @Override // db2
    public final boolean d() {
        zw1 zw1Var = this.E0;
        TLRPC.User user = zw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            zw1Var.showDialog(new ns2(zw1Var, zw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = zw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        zw1Var.showDialog(new ns2(zw1Var, zw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // db2
    public final void f() {
        zw1 zw1Var = this.E0;
        zw1Var.Fa(zw1Var.m8() ? "" : null);
    }

    @Override // db2
    public final boolean o() {
        return this.E0.j4 == 3;
    }
}

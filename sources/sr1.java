// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class sr1 extends z92 {
    public final /* synthetic */ zv1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(zv1 zv1Var, Context context, zv1 zv1Var2, boolean z, k0c k0cVar) {
        super(context, zv1Var2, z, k0cVar);
        this.B0 = zv1Var;
    }

    @Override // z92
    public final boolean a() {
        boolean z;
        zv1 zv1Var = this.B0;
        if (zv1Var.tb || zv1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) zv1Var).inBubbleMode;
        if (z || zv1Var.l0 == null || zv1Var.I3) {
            return false;
        }
        return (!zv1Var.i8() || zv1Var.y4) && !moc.B(zv1Var.f);
    }

    @Override // z92
    public final boolean d() {
        zv1 zv1Var = this.B0;
        TLRPC.User user = zv1Var.f;
        if (user != null && user.linked_community_id != 0) {
            zv1Var.showDialog(new gr2(zv1Var, zv1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = zv1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        zv1Var.showDialog(new gr2(zv1Var, zv1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // z92
    public final void f() {
        zv1 zv1Var = this.B0;
        zv1Var.Aa(zv1Var.h8() ? "" : null);
    }

    @Override // z92
    public final boolean o() {
        return this.B0.h4 == 3;
    }
}

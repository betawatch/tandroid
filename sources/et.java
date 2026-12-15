// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class et implements neb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gt c;

    public et(gt gtVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gtVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // neb
    public final void a() {
        z49 z49Var = ((dt) this.a).f;
        if (z49Var != null) {
            z49Var.a(true, true);
        }
        to6 to6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        to6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

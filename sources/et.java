// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class et implements qeb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gt c;

    public et(gt gtVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gtVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // qeb
    public final void a() {
        c59 c59Var = ((dt) this.a).f;
        if (c59Var != null) {
            c59Var.a(true, true);
        }
        wo6 wo6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        wo6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

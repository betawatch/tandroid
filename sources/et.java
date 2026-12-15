// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class et implements keb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gt c;

    public et(gt gtVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gtVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // keb
    public final void a() {
        w49 w49Var = ((dt) this.a).f;
        if (w49Var != null) {
            w49Var.a(true, true);
        }
        ro6 ro6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        ro6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

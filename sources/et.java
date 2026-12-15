// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class et implements oeb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gt c;

    public et(gt gtVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gtVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // oeb
    public final void a() {
        a59 a59Var = ((dt) this.a).f;
        if (a59Var != null) {
            a59Var.a(true, true);
        }
        uo6 uo6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        uo6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

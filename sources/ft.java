// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ft implements n7b {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ ht c;

    public ft(ht htVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = htVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // n7b
    public final void a() {
        jy8 jy8Var = ((et) this.a).f;
        if (jy8Var != null) {
            jy8Var.a(true, true);
        }
        zj6 zj6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        zj6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class eu implements znb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gu c;

    public eu(gu guVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = guVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // znb
    public final void a() {
        id9 id9Var = ((du) this.a).f;
        if (id9Var != null) {
            id9Var.a(true, true);
        }
        fv6 fv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        fv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class eu implements anb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gu c;

    public eu(gu guVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = guVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // anb
    public final void a() {
        ic9 ic9Var = ((du) this.a).f;
        if (ic9Var != null) {
            ic9Var.a(true, true);
        }
        dv6 dv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        dv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

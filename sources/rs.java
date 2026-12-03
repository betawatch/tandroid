// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rs implements kab {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ ts c;

    public rs(ts tsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = tsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // kab
    public final void a() {
        d19 d19Var = ((qs) this.a).f;
        if (d19Var != null) {
            d19Var.a(true, true);
        }
        zl6 zl6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        zl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

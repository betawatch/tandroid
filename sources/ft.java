// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ft implements jmb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ ht c;

    public ft(ht htVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = htVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // jmb
    public final void a() {
        ub9 ub9Var = ((et) this.a).f;
        if (ub9Var != null) {
            ub9Var.a(true, true);
        }
        cu6 cu6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        cu6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

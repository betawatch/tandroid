// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class es implements s9b {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gs c;

    public es(gs gsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // s9b
    public final void a() {
        n09 n09Var = ((ds) this.a).f;
        if (n09Var != null) {
            n09Var.a(true, true);
        }
        fl6 fl6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        fl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

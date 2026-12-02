// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

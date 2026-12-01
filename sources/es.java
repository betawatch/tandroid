// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class es implements r9b {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gs c;

    public es(gs gsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // r9b
    public final void a() {
        m09 m09Var = ((ds) this.a).f;
        if (m09Var != null) {
            m09Var.a(true, true);
        }
        gl6 gl6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        gl6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

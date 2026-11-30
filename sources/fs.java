// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fs implements g7b {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ hs c;

    public fs(hs hsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = hsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // g7b
    public final void a() {
        ay8 ay8Var = ((es) this.a).f;
        if (ay8Var != null) {
            ay8Var.a(true, true);
        }
        ej6 ej6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        ej6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

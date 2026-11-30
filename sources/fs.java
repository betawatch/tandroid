// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fs implements n8b {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ hs c;

    public fs(hs hsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = hsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // n8b
    public final void a() {
        jz8 jz8Var = ((es) this.a).f;
        if (jz8Var != null) {
            jz8Var.a(true, true);
        }
        ik6 ik6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        ik6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

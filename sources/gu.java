// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gu implements gob {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ iu c;

    public gu(iu iuVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = iuVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // gob
    public final void a() {
        md9 md9Var = ((fu) this.a).f;
        if (md9Var != null) {
            md9Var.a(true, true);
        }
        mv6 mv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        mv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

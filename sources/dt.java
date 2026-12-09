// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class dt implements ddb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ ft c;

    public dt(ft ftVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = ftVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // ddb
    public final void a() {
        f49 f49Var = ((ct) this.a).f;
        if (f49Var != null) {
            f49Var.a(true, true);
        }
        wn6 wn6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        wn6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ss implements xbb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ us c;

    public ss(us usVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = usVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // xbb
    public final void a() {
        l29 l29Var = ((rs) this.a).f;
        if (l29Var != null) {
            l29Var.a(true, true);
        }
        lm6 lm6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        lm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

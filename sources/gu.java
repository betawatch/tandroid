// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gu implements hnb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ iu c;

    public gu(iu iuVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = iuVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // hnb
    public final void a() {
        mc9 mc9Var = ((fu) this.a).f;
        if (mc9Var != null) {
            mc9Var.a(true, true);
        }
        jv6 jv6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        jv6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

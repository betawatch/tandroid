// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class et implements lgb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ gt c;

    public et(gt gtVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = gtVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // lgb
    public final void a() {
        w69 w69Var = ((dt) this.a).f;
        if (w69Var != null) {
            w69Var.a(true, true);
        }
        kp6 kp6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        kp6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

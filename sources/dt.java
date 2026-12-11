// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dt implements ycb {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ ft c;

    public dt(ft ftVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = ftVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // ycb
    public final void a() {
        u39 u39Var = ((ct) this.a).f;
        if (u39Var != null) {
            u39Var.a(true, true);
        }
        vn6 vn6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        vn6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

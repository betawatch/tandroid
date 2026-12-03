// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ss implements lab {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ us c;

    public ss(us usVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = usVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // lab
    public final void a() {
        e19 e19Var = ((rs) this.a).f;
        if (e19Var != null) {
            e19Var.a(true, true);
        }
        bm6 bm6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        bm6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

// default package

import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class rs implements lab {
    public final /* synthetic */ View a;
    public final /* synthetic */ TLRPC.StickerSetCovered b;
    public final /* synthetic */ ts c;

    public rs(ts tsVar, View view, TLRPC.StickerSetCovered stickerSetCovered) {
        this.c = tsVar;
        this.a = view;
        this.b = stickerSetCovered;
    }

    @Override // lab
    public final void a() {
        e19 e19Var = ((qs) this.a).f;
        if (e19Var != null) {
            e19Var.a(true, true);
        }
        am6 am6Var = this.c.a;
        TLRPC.StickerSetCovered stickerSetCovered = this.b;
        am6Var.k(stickerSetCovered.set.id, stickerSetCovered);
    }
}

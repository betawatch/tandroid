// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l8a extends r9a {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ m8a W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8a(m8a m8aVar, Context context, l9a l9aVar, View view, f9a f9aVar, wie wieVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(m8aVar.e, context, l9aVar, view, f9aVar, wieVar);
        this.W = m8aVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // r9a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}

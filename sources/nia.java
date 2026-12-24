// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nia extends tja {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ oia W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nia(oia oiaVar, Context context, nja njaVar, View view, hja hjaVar, h8c h8cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(oiaVar.e, context, njaVar, view, hjaVar, h8cVar);
        this.W = oiaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // tja, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}

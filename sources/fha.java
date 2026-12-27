// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fha extends lia {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ gha W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fha(gha ghaVar, Context context, fia fiaVar, View view, zha zhaVar, bqd bqdVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(ghaVar.e, context, fiaVar, view, zhaVar, bqdVar);
        this.W = ghaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // lia, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}

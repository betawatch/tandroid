// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v2a extends c4a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ w2a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2a(w2a w2aVar, Context context, v3a v3aVar, View view, p3a p3aVar, wqb wqbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(w2aVar.e, context, v3aVar, view, p3aVar, wqbVar);
        this.T = w2aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // c4a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n2a extends u3a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ o2a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2a(o2a o2aVar, Context context, n3a n3aVar, View view, h3a h3aVar, kqb kqbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(o2aVar.e, context, n3aVar, view, h3aVar, kqbVar);
        this.T = o2aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // u3a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

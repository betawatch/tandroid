// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class t7a extends a9a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ u7a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7a(u7a u7aVar, Context context, t8a t8aVar, View view, n8a n8aVar, ewb ewbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(u7aVar.e, context, t8aVar, view, n8aVar, ewbVar);
        this.T = u7aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // a9a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class b9a extends jaa {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ c9a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9a(c9a c9aVar, Context context, baa baaVar, View view, v9a v9aVar, ayb aybVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(c9aVar.e, context, baaVar, view, v9aVar, aybVar);
        this.T = c9aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // jaa, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

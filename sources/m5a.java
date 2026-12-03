// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m5a extends t6a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ n5a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5a(n5a n5aVar, Context context, m6a m6aVar, View view, g6a g6aVar, rtb rtbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(n5aVar.e, context, m6aVar, view, g6aVar, rtbVar);
        this.T = n5aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // t6a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class d9a extends laa {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ e9a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9a(e9a e9aVar, Context context, daa daaVar, View view, x9a x9aVar, cyb cybVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(e9aVar.e, context, daaVar, view, x9aVar, cybVar);
        this.T = e9aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // laa, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class a9a extends iaa {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ b9a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9a(b9a b9aVar, Context context, aaa aaaVar, View view, u9a u9aVar, yxb yxbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(b9aVar.e, context, aaaVar, view, u9aVar, yxbVar);
        this.T = b9aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // iaa, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

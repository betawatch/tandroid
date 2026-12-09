// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a8a extends i9a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ b8a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8a(b8a b8aVar, Context context, b9a b9aVar, View view, u8a u8aVar, iwb iwbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(b8aVar.e, context, b9aVar, view, u8aVar, iwbVar);
        this.T = b8aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // i9a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

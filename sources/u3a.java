// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u3a extends b5a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ v3a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3a(v3a v3aVar, Context context, u4a u4aVar, View view, o4a o4aVar, trb trbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(v3aVar.e, context, u4aVar, view, o4aVar, trbVar);
        this.T = v3aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // b5a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

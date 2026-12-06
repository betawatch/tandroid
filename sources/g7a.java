// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g7a extends n8a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ h7a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7a(h7a h7aVar, Context context, g8a g8aVar, View view, a8a a8aVar, nvb nvbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(h7aVar.e, context, g8aVar, view, a8aVar, nvbVar);
        this.T = h7aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // n8a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

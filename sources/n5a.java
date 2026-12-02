// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class n5a extends u6a {
    public final /* synthetic */ View R;
    public final /* synthetic */ TL_stars.TL_starGiftUnique S;
    public final /* synthetic */ o5a T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5a(o5a o5aVar, Context context, n6a n6aVar, View view, h6a h6aVar, stb stbVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(o5aVar.e, context, n6aVar, view, h6aVar, stbVar);
        this.T = o5aVar;
        this.R = view2;
        this.S = tL_starGiftUnique;
    }

    @Override // u6a, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.T.e.Y0 = null;
    }
}

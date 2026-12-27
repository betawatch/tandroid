// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fia extends lja {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ gia W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fia(gia giaVar, Context context, fja fjaVar, View view, zia ziaVar, krd krdVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(giaVar.e, context, fjaVar, view, ziaVar, krdVar);
        this.W = giaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // lja, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}

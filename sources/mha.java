// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mha extends tia {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ nha W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mha(nha nhaVar, Context context, nia niaVar, View view, gia giaVar, z6c z6cVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(nhaVar.e, context, niaVar, view, giaVar, z6cVar);
        this.W = nhaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // tia, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}

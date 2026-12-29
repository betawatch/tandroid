// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gaa extends mba {
    public final /* synthetic */ View U;
    public final /* synthetic */ TL_stars.TL_starGiftUnique V;
    public final /* synthetic */ haa W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gaa(haa haaVar, Context context, gba gbaVar, View view, aba abaVar, ule uleVar, View view2, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        super(haaVar.e, context, gbaVar, view, abaVar, uleVar);
        this.W = haaVar;
        this.U = view2;
        this.V = tL_starGiftUnique;
    }

    @Override // mba, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}

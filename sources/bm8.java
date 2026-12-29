// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bm8 extends ugf {
    public final /* synthetic */ PhotoViewer l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bm8(PhotoViewer photoViewer, Context context, gk8 gk8Var) {
        super(context, gk8Var);
        this.l0 = photoViewer;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable[] drawableArr = PhotoViewer.m9;
        this.l0.T2();
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Drawable[] drawableArr = PhotoViewer.m9;
            this.l0.T2();
        }
    }
}

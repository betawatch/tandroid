// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jr8 extends w0d {
    public final /* synthetic */ PhotoViewer l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr8(PhotoViewer photoViewer, Context context, op8 op8Var) {
        super(context, op8Var);
        this.l0 = photoViewer;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Drawable[] drawableArr = PhotoViewer.i9;
        this.l0.R2();
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Drawable[] drawableArr = PhotoViewer.i9;
            this.l0.R2();
        }
    }
}

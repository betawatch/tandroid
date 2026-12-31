// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gh8 extends xof {
    public final /* synthetic */ PhotoViewer l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh8(PhotoViewer photoViewer, Context context, lf8 lf8Var) {
        super(context, lf8Var);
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

// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class me8 extends vof {
    public final /* synthetic */ PhotoViewer l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public me8(PhotoViewer photoViewer, Context context, sc8 sc8Var) {
        super(context, sc8Var);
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

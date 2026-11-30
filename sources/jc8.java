// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc8 implements ahc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tp6 b;

    public /* synthetic */ jc8(tp6 tp6Var, byte b) {
        this.a = b;
        this.b = tp6Var;
    }

    @Override // ahc
    public final void a(og4 og4Var) {
        byte b = this.a;
        tp6 tp6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.d9;
                og4Var.c(new wj6(tp6Var, (byte) 29));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.d9;
                og4Var.c(new wj6(tp6Var, (byte) 29));
                break;
        }
    }
}

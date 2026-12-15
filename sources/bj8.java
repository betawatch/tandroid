// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj8 implements uoc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu6 b;

    public /* synthetic */ bj8(wu6 wu6Var, byte b) {
        this.a = b;
        this.b = wu6Var;
    }

    @Override // uoc
    public final void a(sj4 sj4Var) {
        byte b = this.a;
        wu6 wu6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                sj4Var.c(new pv2(wu6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                sj4Var.c(new pv2(wu6Var));
                break;
        }
    }
}

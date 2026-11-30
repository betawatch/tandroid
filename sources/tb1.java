// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tb1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb1 b;

    public /* synthetic */ tb1(wb1 wb1Var, byte b) {
        this.a = b;
        this.b = wb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wb1 wb1Var = this.b;
        switch (b) {
            case 0:
                if (wb1Var.o1) {
                    wb1Var.o1 = false;
                    wb1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.d9;
                wb1Var.setVisibility(8);
                break;
        }
    }
}

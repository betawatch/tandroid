// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                Drawable[] drawableArr = PhotoViewer.e9;
                wb1Var.setVisibility(8);
                break;
        }
    }
}

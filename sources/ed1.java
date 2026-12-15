// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd1 b;

    public /* synthetic */ ed1(hd1 hd1Var, byte b) {
        this.a = b;
        this.b = hd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (hd1Var.o1) {
                    hd1Var.o1 = false;
                    hd1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.f9;
                hd1Var.setVisibility(8);
                break;
        }
    }
}

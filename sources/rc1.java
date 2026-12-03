// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc1 b;

    public /* synthetic */ rc1(uc1 uc1Var, byte b) {
        this.a = b;
        this.b = uc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (uc1Var.o1) {
                    uc1Var.o1 = false;
                    uc1Var.invalidate();
                    break;
                }
                break;
            default:
                Drawable[] drawableArr = PhotoViewer.e9;
                uc1Var.setVisibility(8);
                break;
        }
    }
}

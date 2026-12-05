// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg8 implements zlc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;

    public /* synthetic */ tg8(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override // zlc
    public final void a(vi4 vi4Var) {
        byte b = this.a;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                vi4Var.c(new or3(ys6Var));
                break;
            default:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                vi4Var.c(new or3(ys6Var));
                break;
        }
    }
}

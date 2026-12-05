// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ qa7(eb7 eb7Var, EditText editText, byte b) {
        this.a = b;
        this.b = eb7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!eb7Var.t0) {
                    try {
                        Window window = eb7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        eb7Var.t0 = true;
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                pl.f3(new qa7(eb7Var, editText, b2), 100L);
                break;
            default:
                pl.G3(editText);
                if (eb7Var.W != null) {
                    eb7Var.b(eb7Var.r0);
                    eb7Var.X.setScaleX(eb7Var.W.getScaleX());
                    eb7Var.X.setScaleY(eb7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

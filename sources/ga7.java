// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ga7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ ga7(ua7 ua7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ua7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!ua7Var.t0) {
                    try {
                        Window window = ua7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ua7Var.t0 = true;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                pl.f3(new ga7(ua7Var, editText, b2), 100L);
                break;
            default:
                pl.G3(editText);
                if (ua7Var.W != null) {
                    ua7Var.b(ua7Var.r0);
                    ua7Var.X.setScaleX(ua7Var.W.getScaleX());
                    ua7Var.X.setScaleY(ua7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ rd7(fe7 fe7Var, EditText editText, byte b) {
        this.a = b;
        this.b = fe7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        fe7 fe7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!fe7Var.t0) {
                    try {
                        Window window = fe7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        fe7Var.t0 = true;
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                bm.h3(new rd7(fe7Var, editText, b2), 100L);
                break;
            default:
                bm.I3(editText);
                if (fe7Var.W != null) {
                    fe7Var.b(fe7Var.r0);
                    fe7Var.X.setScaleX(fe7Var.W.getScaleX());
                    fe7Var.X.setScaleY(fe7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ fa7(ta7 ta7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ta7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!ta7Var.t0) {
                    try {
                        Window window = ta7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ta7Var.t0 = true;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                ol.e3(new fa7(ta7Var, editText, b2), 100L);
                break;
            default:
                ol.F3(editText);
                if (ta7Var.W != null) {
                    ta7Var.b(ta7Var.r0);
                    ta7Var.X.setScaleX(ta7Var.W.getScaleX());
                    ta7Var.X.setScaleY(ta7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

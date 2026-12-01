// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aa7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ m97(aa7 aa7Var, EditText editText, byte b) {
        this.a = b;
        this.b = aa7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!aa7Var.t0) {
                    try {
                        Window window = aa7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        aa7Var.t0 = true;
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
                gl.e3(new m97(aa7Var, editText, b2), 100L);
                break;
            default:
                gl.F3(editText);
                if (aa7Var.W != null) {
                    aa7Var.b(aa7Var.r0);
                    aa7Var.X.setScaleX(aa7Var.W.getScaleX());
                    aa7Var.X.setScaleY(aa7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

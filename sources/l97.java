// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z97 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ l97(z97 z97Var, EditText editText, byte b) {
        this.a = b;
        this.b = z97Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!z97Var.t0) {
                    try {
                        Window window = z97Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        z97Var.t0 = true;
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                gl.e3(new l97(z97Var, editText, b2), 100L);
                break;
            default:
                gl.F3(editText);
                if (z97Var.W != null) {
                    z97Var.b(z97Var.r0);
                    z97Var.X.setScaleX(z97Var.W.getScaleX());
                    z97Var.X.setScaleY(z97Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x77 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ j77(x77 x77Var, EditText editText, byte b) {
        this.a = b;
        this.b = x77Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        x77 x77Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!x77Var.t0) {
                    try {
                        Window window = x77Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        x77Var.t0 = true;
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
                gl.e3(new j77(x77Var, editText, b2), 100L);
                break;
            default:
                gl.F3(editText);
                if (x77Var.W != null) {
                    x77Var.b(x77Var.r0);
                    x77Var.X.setScaleX(x77Var.W.getScaleX());
                    x77Var.X.setScaleY(x77Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

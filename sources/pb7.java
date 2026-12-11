// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ pb7(dc7 dc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = dc7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!dc7Var.t0) {
                    try {
                        Window window = dc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        dc7Var.t0 = true;
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                am.g3(new pb7(dc7Var, editText, b2), 100L);
                break;
            default:
                am.H3(editText);
                if (dc7Var.W != null) {
                    dc7Var.b(dc7Var.r0);
                    dc7Var.X.setScaleX(dc7Var.W.getScaleX());
                    dc7Var.X.setScaleY(dc7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

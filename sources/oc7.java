// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ oc7(cd7 cd7Var, EditText editText, byte b) {
        this.a = b;
        this.b = cd7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!cd7Var.t0) {
                    try {
                        Window window = cd7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        cd7Var.t0 = true;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                bm.g3(new oc7(cd7Var, editText, b2), 100L);
                break;
            default:
                bm.H3(editText);
                if (cd7Var.W != null) {
                    cd7Var.b(cd7Var.r0);
                    cd7Var.X.setScaleX(cd7Var.W.getScaleX());
                    cd7Var.X.setScaleY(cd7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

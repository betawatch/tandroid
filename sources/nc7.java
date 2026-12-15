// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ nc7(bd7 bd7Var, EditText editText, byte b) {
        this.a = b;
        this.b = bd7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!bd7Var.t0) {
                    try {
                        Window window = bd7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        bd7Var.t0 = true;
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
                bm.g3(new nc7(bd7Var, editText, b2), 100L);
                break;
            default:
                bm.H3(editText);
                if (bd7Var.W != null) {
                    bd7Var.b(bd7Var.r0);
                    bd7Var.X.setScaleX(bd7Var.W.getScaleX());
                    bd7Var.X.setScaleY(bd7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ gc7(vc7 vc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = vc7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        vc7 vc7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!vc7Var.w0) {
                    try {
                        Window window = vc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        vc7Var.w0 = true;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                nm.i3(new gc7(vc7Var, editText, b2), 100L);
                break;
            default:
                nm.J3(editText);
                if (vc7Var.Z != null) {
                    vc7Var.b(vc7Var.u0);
                    vc7Var.a0.setScaleX(vc7Var.Z.getScaleX());
                    vc7Var.a0.setScaleY(vc7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

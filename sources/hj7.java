// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vj7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ hj7(vj7 vj7Var, EditText editText, byte b) {
        this.a = b;
        this.b = vj7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        vj7 vj7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!vj7Var.w0) {
                    try {
                        Window window = vj7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        vj7Var.w0 = true;
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                an.i3(new hj7(vj7Var, editText, b2), 100L);
                break;
            default:
                an.J3(editText);
                if (vj7Var.Z != null) {
                    vj7Var.b(vj7Var.u0);
                    vj7Var.a0.setScaleX(vj7Var.Z.getScaleX());
                    vj7Var.a0.setScaleY(vj7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

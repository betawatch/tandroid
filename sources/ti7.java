// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hj7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ ti7(hj7 hj7Var, EditText editText, byte b) {
        this.a = b;
        this.b = hj7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        hj7 hj7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!hj7Var.w0) {
                    try {
                        Window window = hj7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        hj7Var.w0 = true;
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                an.i3(new ti7(hj7Var, editText, b2), 100L);
                break;
            default:
                an.J3(editText);
                if (hj7Var.Z != null) {
                    hj7Var.b(hj7Var.u0);
                    hj7Var.a0.setScaleX(hj7Var.Z.getScaleX());
                    hj7Var.a0.setScaleY(hj7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

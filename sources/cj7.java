// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ cj7(qj7 qj7Var, EditText editText, byte b) {
        this.a = b;
        this.b = qj7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        qj7 qj7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!qj7Var.w0) {
                    try {
                        Window window = qj7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        qj7Var.w0 = true;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                cn.h3(new cj7(qj7Var, editText, b2), 100L);
                break;
            default:
                cn.I3(editText);
                if (qj7Var.Z != null) {
                    qj7Var.b(qj7Var.u0);
                    qj7Var.a0.setScaleX(qj7Var.Z.getScaleX());
                    qj7Var.a0.setScaleY(qj7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class md7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ md7(be7 be7Var, EditText editText, byte b) {
        this.a = b;
        this.b = be7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!be7Var.w0) {
                    try {
                        Window window = be7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        be7Var.w0 = true;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                nm.i3(new md7(be7Var, editText, b2), 100L);
                break;
            default:
                nm.J3(editText);
                if (be7Var.Z != null) {
                    be7Var.b(be7Var.u0);
                    be7Var.a0.setScaleX(be7Var.Z.getScaleX());
                    be7Var.a0.setScaleY(be7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

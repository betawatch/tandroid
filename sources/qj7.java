// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ qj7(fk7 fk7Var, EditText editText, byte b) {
        this.a = b;
        this.b = fk7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        fk7 fk7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!fk7Var.w0) {
                    try {
                        Window window = fk7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        fk7Var.w0 = true;
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                cn.h3(new qj7(fk7Var, editText, b2), 100L);
                break;
            default:
                cn.I3(editText);
                if (fk7Var.Z != null) {
                    fk7Var.b(fk7Var.u0);
                    fk7Var.a0.setScaleX(fk7Var.Z.getScaleX());
                    fk7Var.a0.setScaleY(fk7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ fi7(ui7 ui7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ui7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!ui7Var.w0) {
                    try {
                        Window window = ui7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ui7Var.w0 = true;
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                cm.g3(new fi7(ui7Var, editText, b2), 100L);
                break;
            default:
                cm.H3(editText);
                if (ui7Var.Z != null) {
                    ui7Var.b(ui7Var.u0);
                    ui7Var.a0.setScaleX(ui7Var.Z.getScaleX());
                    ui7Var.a0.setScaleY(ui7Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

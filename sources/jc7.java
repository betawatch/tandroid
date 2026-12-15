// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ jc7(yc7 yc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = yc7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        yc7 yc7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!yc7Var.t0) {
                    try {
                        Window window = yc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        yc7Var.t0 = true;
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                bm.g3(new jc7(yc7Var, editText, b2), 100L);
                break;
            default:
                bm.H3(editText);
                if (yc7Var.W != null) {
                    yc7Var.b(yc7Var.r0);
                    yc7Var.X.setScaleX(yc7Var.W.getScaleX());
                    yc7Var.X.setScaleY(yc7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

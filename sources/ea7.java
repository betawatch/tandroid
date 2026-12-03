// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ea7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ ea7(sa7 sa7Var, EditText editText, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!sa7Var.t0) {
                    try {
                        Window window = sa7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        sa7Var.t0 = true;
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                ol.e3(new ea7(sa7Var, editText, b2), 100L);
                break;
            default:
                ol.F3(editText);
                if (sa7Var.W != null) {
                    sa7Var.b(sa7Var.r0);
                    sa7Var.X.setScaleX(sa7Var.W.getScaleX());
                    sa7Var.X.setScaleY(sa7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

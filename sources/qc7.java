// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ qc7(ed7 ed7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ed7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ed7 ed7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!ed7Var.t0) {
                    try {
                        Window window = ed7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ed7Var.t0 = true;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                bm.g3(new qc7(ed7Var, editText, b2), 100L);
                break;
            default:
                bm.H3(editText);
                if (ed7Var.W != null) {
                    ed7Var.b(ed7Var.r0);
                    ed7Var.X.setScaleX(ed7Var.W.getScaleX());
                    ed7Var.X.setScaleY(ed7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

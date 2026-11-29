// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r87 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ d87(r87 r87Var, EditText editText, byte b) {
        this.a = b;
        this.b = r87Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!r87Var.t0) {
                    try {
                        Window window = r87Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        r87Var.t0 = true;
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                hm.d3(new d87(r87Var, editText, b2), 100L);
                break;
            default:
                hm.E3(editText);
                if (r87Var.W != null) {
                    r87Var.b(r87Var.r0);
                    r87Var.X.setScaleX(r87Var.W.getScaleX());
                    r87Var.X.setScaleY(r87Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

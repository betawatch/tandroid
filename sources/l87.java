// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l87 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z87 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ l87(z87 z87Var, EditText editText, byte b) {
        this.a = b;
        this.b = z87Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!z87Var.t0) {
                    try {
                        Window window = z87Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        z87Var.t0 = true;
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                hl.e3(new l87(z87Var, editText, b2), 100L);
                break;
            default:
                hl.F3(editText);
                if (z87Var.W != null) {
                    z87Var.b(z87Var.r0);
                    z87Var.X.setScaleX(z87Var.W.getScaleX());
                    z87Var.X.setScaleY(z87Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

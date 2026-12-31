// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class i97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w97 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ i97(w97 w97Var, EditText editText, byte b) {
        this.a = b;
        this.b = w97Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!w97Var.w0) {
                    try {
                        Window window = w97Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        w97Var.w0 = true;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                pm.i3(new i97(w97Var, editText, b2), 100L);
                break;
            default:
                pm.J3(editText);
                if (w97Var.Z != null) {
                    w97Var.b(w97Var.u0);
                    w97Var.a0.setScaleX(w97Var.Z.getScaleX());
                    w97Var.a0.setScaleY(w97Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u67 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h77 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ u67(h77 h77Var, EditText editText, byte b) {
        this.a = b;
        this.b = h77Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        h77 h77Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!h77Var.w0) {
                    try {
                        Window window = h77Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        h77Var.w0 = true;
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                pm.i3(new u67(h77Var, editText, b2), 100L);
                break;
            default:
                pm.J3(editText);
                if (h77Var.Z != null) {
                    h77Var.b(h77Var.u0);
                    h77Var.a0.setScaleX(h77Var.Z.getScaleX());
                    h77Var.a0.setScaleY(h77Var.Z.getScaleY());
                    break;
                }
                break;
        }
    }
}

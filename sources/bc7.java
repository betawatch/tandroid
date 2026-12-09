// default package

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc7 b;
    public final /* synthetic */ EditText c;

    public /* synthetic */ bc7(pc7 pc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = pc7Var;
        this.c = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        pc7 pc7Var = this.b;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!pc7Var.t0) {
                    try {
                        Window window = pc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        pc7Var.t0 = true;
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                bm.g3(new bc7(pc7Var, editText, b2), 100L);
                break;
            default:
                bm.H3(editText);
                if (pc7Var.W != null) {
                    pc7Var.b(pc7Var.r0);
                    pc7Var.X.setScaleX(pc7Var.W.getScaleX());
                    pc7Var.X.setScaleY(pc7Var.W.getScaleY());
                    break;
                }
                break;
        }
    }
}

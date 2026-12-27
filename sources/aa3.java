// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ da3 b;

    public /* synthetic */ aa3(da3 da3Var, byte b) {
        this.a = b;
        this.b = da3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        da3 da3Var = this.b;
        switch (b) {
            case 0:
                if (da3Var.b == null && (view = da3Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        da3Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = da3Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || da3Var.e) {
                        try {
                            da3Var.performHapticFeedback(3, 2);
                            da3Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        da3Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        da3Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (da3Var.f) {
                            da3Var.postDelayed(da3Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                da3Var.n = false;
                da3Var.f = true;
                da3Var.h.run();
                break;
        }
    }
}

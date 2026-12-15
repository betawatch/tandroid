// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c83 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f83 b;

    public /* synthetic */ c83(f83 f83Var, byte b) {
        this.a = b;
        this.b = f83Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        f83 f83Var = this.b;
        switch (b) {
            case 0:
                if (f83Var.b == null && (view = f83Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        f83Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = f83Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || f83Var.e) {
                        try {
                            f83Var.performHapticFeedback(3, 2);
                            f83Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        f83Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        f83Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (f83Var.f) {
                            f83Var.postDelayed(f83Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                f83Var.n = false;
                f83Var.f = true;
                f83Var.h.run();
                break;
        }
    }
}

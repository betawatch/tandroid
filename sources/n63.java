// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n63 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q63 b;

    public /* synthetic */ n63(q63 q63Var, byte b) {
        this.a = b;
        this.b = q63Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        q63 q63Var = this.b;
        switch (b) {
            case 0:
                if (q63Var.b == null && (view = q63Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        q63Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = q63Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || q63Var.e) {
                        try {
                            q63Var.performHapticFeedback(3, 2);
                            q63Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        q63Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        q63Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (q63Var.f) {
                            q63Var.postDelayed(q63Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                q63Var.n = false;
                q63Var.f = true;
                q63Var.h.run();
                break;
        }
    }
}

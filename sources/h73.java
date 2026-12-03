// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k73 b;

    public /* synthetic */ h73(k73 k73Var, byte b) {
        this.a = b;
        this.b = k73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        k73 k73Var = this.b;
        switch (b) {
            case 0:
                if (k73Var.b == null && (view = k73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        k73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = k73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || k73Var.e) {
                        try {
                            k73Var.performHapticFeedback(3, 2);
                            k73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        k73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        k73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (k73Var.f) {
                            k73Var.postDelayed(k73Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                k73Var.n = false;
                k73Var.f = true;
                k73Var.h.run();
                break;
        }
    }
}

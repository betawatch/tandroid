// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j73 b;

    public /* synthetic */ g73(j73 j73Var, byte b) {
        this.a = b;
        this.b = j73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        j73 j73Var = this.b;
        switch (b) {
            case 0:
                if (j73Var.b == null && (view = j73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        j73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = j73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || j73Var.e) {
                        try {
                            j73Var.performHapticFeedback(3, 2);
                            j73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        j73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        j73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (j73Var.f) {
                            j73Var.postDelayed(j73Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                j73Var.n = false;
                j73Var.f = true;
                j73Var.h.run();
                break;
        }
    }
}

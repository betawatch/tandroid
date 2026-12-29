// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class f73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i73 b;

    public /* synthetic */ f73(i73 i73Var, byte b) {
        this.a = b;
        this.b = i73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        i73 i73Var = this.b;
        switch (b) {
            case 0:
                if (i73Var.b == null && (view = i73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        i73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = i73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || i73Var.e) {
                        try {
                            i73Var.performHapticFeedback(3, 2);
                            i73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        i73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        i73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (i73Var.f) {
                            i73Var.postDelayed(i73Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                i73Var.n = false;
                i73Var.f = true;
                i73Var.h.run();
                break;
        }
    }
}

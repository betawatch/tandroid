// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n73 b;

    public /* synthetic */ k73(n73 n73Var, byte b) {
        this.a = b;
        this.b = n73Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        n73 n73Var = this.b;
        switch (b) {
            case 0:
                if (n73Var.b == null && (view = n73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        n73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = n73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || n73Var.e) {
                        try {
                            n73Var.performHapticFeedback(3, 2);
                            n73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        n73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        n73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (n73Var.f) {
                            n73Var.postDelayed(n73Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                n73Var.n = false;
                n73Var.f = true;
                n73Var.h.run();
                break;
        }
    }
}

// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v53 b;

    public /* synthetic */ s53(v53 v53Var, byte b) {
        this.a = b;
        this.b = v53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        v53 v53Var = this.b;
        switch (b) {
            case 0:
                if (v53Var.b == null && (view = v53Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        v53Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = v53Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || v53Var.e) {
                        try {
                            v53Var.performHapticFeedback(3, 2);
                            v53Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        v53Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        v53Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (v53Var.f) {
                            v53Var.postDelayed(v53Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                v53Var.n = false;
                v53Var.f = true;
                v53Var.h.run();
                break;
        }
    }
}

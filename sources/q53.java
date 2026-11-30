// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t53 b;

    public /* synthetic */ q53(t53 t53Var, byte b) {
        this.a = b;
        this.b = t53Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        t53 t53Var = this.b;
        switch (b) {
            case 0:
                if (t53Var.b == null && (view = t53Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        t53Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = t53Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || t53Var.e) {
                        try {
                            t53Var.performHapticFeedback(3, 2);
                            t53Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        t53Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        t53Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (t53Var.f) {
                            t53Var.postDelayed(t53Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                t53Var.n = false;
                t53Var.f = true;
                t53Var.h.run();
                break;
        }
    }
}

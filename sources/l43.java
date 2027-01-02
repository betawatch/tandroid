// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o43 b;

    public /* synthetic */ l43(o43 o43Var, byte b) {
        this.a = b;
        this.b = o43Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        o43 o43Var = this.b;
        switch (b) {
            case 0:
                if (o43Var.b == null && (view = o43Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        o43Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = o43Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || o43Var.e) {
                        try {
                            o43Var.performHapticFeedback(3, 2);
                            o43Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        o43Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        o43Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (o43Var.f) {
                            o43Var.postDelayed(o43Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                o43Var.n = false;
                o43Var.f = true;
                o43Var.h.run();
                break;
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rt6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ tt6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rt6(tt6 tt6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = tt6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        tt6 tt6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                l98 l98Var = tt6Var.f;
                if (!z && !tt6Var.b.isFocused()) {
                    f = 0.0f;
                }
                l98Var.b(f, f, true);
                if (z) {
                    tt6Var.k0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                ut6 ut6Var = tt6Var.k0;
                l98 l98Var2 = tt6Var.f;
                if (!z && !tt6Var.a.isFocused()) {
                    f = 0.0f;
                }
                l98Var2.b(f, f, true);
                if (!z) {
                    if (tt6Var.I == 2) {
                        tt6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    ut6Var.c.setEditText(this);
                    ut6Var.c.setDispatchBackWhenEmpty(true);
                    if (tt6Var.I == 2) {
                        tt6Var.setCountryButtonText(on6.M0(2131742278, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                tt6 tt6Var = this.h2;
                rt6 rt6Var = tt6Var.a;
                if (i == 67 && tt6Var.b.length() == 0) {
                    rt6Var.requestFocus();
                    rt6Var.setSelection(rt6Var.length());
                    rt6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    ut6 ut6Var = this.h2.k0;
                    short s = ut6.F0;
                    if (!ut6Var.V1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

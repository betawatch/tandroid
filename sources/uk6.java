// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uk6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ xk6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uk6(xk6 xk6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = xk6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        xk6 xk6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                ry7 ry7Var = xk6Var.f;
                if (!z && !xk6Var.b.isFocused()) {
                    f = 0.0f;
                }
                ry7Var.b(f, f, true);
                if (z) {
                    xk6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                yk6 yk6Var = xk6Var.h0;
                ry7 ry7Var2 = xk6Var.f;
                if (!z && !xk6Var.a.isFocused()) {
                    f = 0.0f;
                }
                ry7Var2.b(f, f, true);
                if (!z) {
                    if (xk6Var.F == 2) {
                        xk6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    yk6Var.c.setEditText(this);
                    yk6Var.c.setDispatchBackWhenEmpty(true);
                    if (xk6Var.F == 2) {
                        xk6Var.setCountryButtonText(ve6.M0(2131742409, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                xk6 xk6Var = this.e2;
                uk6 uk6Var = xk6Var.a;
                if (i == 67 && xk6Var.b.length() == 0) {
                    uk6Var.requestFocus();
                    uk6Var.setSelection(uk6Var.length());
                    uk6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.d2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    yk6 yk6Var = this.e2.h0;
                    short s = yk6.A0;
                    if (!yk6Var.L1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

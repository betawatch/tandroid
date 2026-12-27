// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class su6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ uu6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su6(uu6 uu6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = uu6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        uu6 uu6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                y98 y98Var = uu6Var.f;
                if (!z && !uu6Var.b.isFocused()) {
                    f = 0.0f;
                }
                y98Var.b(f, f, true);
                if (z) {
                    uu6Var.m0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                vu6 vu6Var = uu6Var.m0;
                y98 y98Var2 = uu6Var.f;
                if (!z && !uu6Var.a.isFocused()) {
                    f = 0.0f;
                }
                y98Var2.b(f, f, true);
                if (!z) {
                    if (uu6Var.I == 2) {
                        uu6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    vu6Var.c.setEditText(this);
                    vu6Var.c.setDispatchBackWhenEmpty(true);
                    if (uu6Var.I == 2) {
                        uu6Var.setCountryButtonText(oo6.M0(2131742205, null));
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
                uu6 uu6Var = this.h2;
                su6 su6Var = uu6Var.a;
                if (i == 67 && uu6Var.b.length() == 0) {
                    su6Var.requestFocus();
                    su6Var.setSelection(su6Var.length());
                    su6Var.dispatchKeyEvent(keyEvent);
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
                    vu6 vu6Var = this.h2.m0;
                    short s = vu6.G0;
                    if (!vu6Var.d2(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

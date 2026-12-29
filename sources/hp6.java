// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hp6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ jp6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp6(jp6 jp6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = jp6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        jp6 jp6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                w48 w48Var = jp6Var.f;
                if (!z && !jp6Var.b.isFocused()) {
                    f = 0.0f;
                }
                w48Var.b(f, f, true);
                if (z) {
                    jp6Var.m0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                kp6 kp6Var = jp6Var.m0;
                w48 w48Var2 = jp6Var.f;
                if (!z && !jp6Var.a.isFocused()) {
                    f = 0.0f;
                }
                w48Var2.b(f, f, true);
                if (!z) {
                    if (jp6Var.I == 2) {
                        jp6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    kp6Var.c.setEditText(this);
                    kp6Var.c.setDispatchBackWhenEmpty(true);
                    if (jp6Var.I == 2) {
                        jp6Var.setCountryButtonText(fj6.M0(2131742170, null));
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
                jp6 jp6Var = this.h2;
                hp6 hp6Var = jp6Var.a;
                if (i == 67 && jp6Var.b.length() == 0) {
                    hp6Var.requestFocus();
                    hp6Var.setSelection(hp6Var.length());
                    hp6Var.dispatchKeyEvent(keyEvent);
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
                    kp6 kp6Var = this.h2.m0;
                    short s = kp6.G0;
                    if (!kp6Var.d2(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

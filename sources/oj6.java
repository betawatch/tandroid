// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oj6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ qj6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj6(qj6 qj6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = qj6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        qj6 qj6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                qw7 qw7Var = qj6Var.f;
                if (!z && !qj6Var.b.isFocused()) {
                    f = 0.0f;
                }
                qw7Var.b(f, f, true);
                if (z) {
                    qj6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                rj6 rj6Var = qj6Var.h0;
                qw7 qw7Var2 = qj6Var.f;
                if (!z && !qj6Var.a.isFocused()) {
                    f = 0.0f;
                }
                qw7Var2.b(f, f, true);
                if (!z) {
                    if (qj6Var.F == 2) {
                        qj6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    rj6Var.c.setEditText(this);
                    rj6Var.c.setDispatchBackWhenEmpty(true);
                    if (qj6Var.F == 2) {
                        qj6Var.setCountryButtonText(nd6.M0(2131742458, null));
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
                qj6 qj6Var = this.e2;
                oj6 oj6Var = qj6Var.a;
                if (i == 67 && qj6Var.b.length() == 0) {
                    oj6Var.requestFocus();
                    oj6Var.setSelection(oj6Var.length());
                    oj6Var.dispatchKeyEvent(keyEvent);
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
                    rj6 rj6Var = this.e2.h0;
                    short s = rj6.A0;
                    if (!rj6Var.M1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ho6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ jo6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho6(jo6 jo6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = jo6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        jo6 jo6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                x28 x28Var = jo6Var.f;
                if (!z && !jo6Var.b.isFocused()) {
                    f = 0.0f;
                }
                x28Var.b(f, f, true);
                if (z) {
                    jo6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                ko6 ko6Var = jo6Var.h0;
                x28 x28Var2 = jo6Var.f;
                if (!z && !jo6Var.a.isFocused()) {
                    f = 0.0f;
                }
                x28Var2.b(f, f, true);
                if (!z) {
                    if (jo6Var.F == 2) {
                        jo6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    ko6Var.c.setEditText(this);
                    ko6Var.c.setDispatchBackWhenEmpty(true);
                    if (jo6Var.F == 2) {
                        jo6Var.setCountryButtonText(hi6.M0(2131742316, null));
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
                jo6 jo6Var = this.e2;
                ho6 ho6Var = jo6Var.a;
                if (i == 67 && jo6Var.b.length() == 0) {
                    ho6Var.requestFocus();
                    ho6Var.setSelection(ho6Var.length());
                    ho6Var.dispatchKeyEvent(keyEvent);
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
                    ko6 ko6Var = this.e2.h0;
                    short s = ko6.C0;
                    if (!ko6Var.O1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

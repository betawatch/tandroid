// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class io6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ ko6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ io6(ko6 ko6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ko6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        ko6 ko6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                y28 y28Var = ko6Var.f;
                if (!z && !ko6Var.b.isFocused()) {
                    f = 0.0f;
                }
                y28Var.b(f, f, true);
                if (z) {
                    ko6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                lo6 lo6Var = ko6Var.h0;
                y28 y28Var2 = ko6Var.f;
                if (!z && !ko6Var.a.isFocused()) {
                    f = 0.0f;
                }
                y28Var2.b(f, f, true);
                if (!z) {
                    if (ko6Var.F == 2) {
                        ko6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    lo6Var.c.setEditText(this);
                    lo6Var.c.setDispatchBackWhenEmpty(true);
                    if (ko6Var.F == 2) {
                        ko6Var.setCountryButtonText(ii6.M0(2131742316, null));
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
                ko6 ko6Var = this.e2;
                io6 io6Var = ko6Var.a;
                if (i == 67 && ko6Var.b.length() == 0) {
                    io6Var.requestFocus();
                    io6Var.setSelection(io6Var.length());
                    io6Var.dispatchKeyEvent(keyEvent);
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
                    lo6 lo6Var = this.e2.h0;
                    short s = lo6.C0;
                    if (!lo6Var.O1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

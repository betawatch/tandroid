// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nl6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ ql6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl6(ql6 ql6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ql6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        ql6 ql6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                hz7 hz7Var = ql6Var.f;
                if (!z && !ql6Var.b.isFocused()) {
                    f = 0.0f;
                }
                hz7Var.b(f, f, true);
                if (z) {
                    ql6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                rl6 rl6Var = ql6Var.h0;
                hz7 hz7Var2 = ql6Var.f;
                if (!z && !ql6Var.a.isFocused()) {
                    f = 0.0f;
                }
                hz7Var2.b(f, f, true);
                if (!z) {
                    if (ql6Var.F == 2) {
                        ql6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    rl6Var.c.setEditText(this);
                    rl6Var.c.setDispatchBackWhenEmpty(true);
                    if (ql6Var.F == 2) {
                        ql6Var.setCountryButtonText(of6.M0(2131742403, null));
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
                ql6 ql6Var = this.e2;
                nl6 nl6Var = ql6Var.a;
                if (i == 67 && ql6Var.b.length() == 0) {
                    nl6Var.requestFocus();
                    nl6Var.setSelection(nl6Var.length());
                    nl6Var.dispatchKeyEvent(keyEvent);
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
                    rl6 rl6Var = this.e2.h0;
                    short s = rl6.A0;
                    if (!rl6Var.M1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

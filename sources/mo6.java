// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mo6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ oo6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mo6(oo6 oo6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = oo6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        oo6 oo6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                f38 f38Var = oo6Var.f;
                if (!z && !oo6Var.b.isFocused()) {
                    f = 0.0f;
                }
                f38Var.b(f, f, true);
                if (z) {
                    oo6Var.m0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                po6 po6Var = oo6Var.m0;
                f38 f38Var2 = oo6Var.f;
                if (!z && !oo6Var.a.isFocused()) {
                    f = 0.0f;
                }
                f38Var2.b(f, f, true);
                if (!z) {
                    if (oo6Var.I == 2) {
                        oo6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    po6Var.c.setEditText(this);
                    po6Var.c.setDispatchBackWhenEmpty(true);
                    if (oo6Var.I == 2) {
                        oo6Var.setCountryButtonText(ki6.M0(2131742205, null));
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
                oo6 oo6Var = this.h2;
                mo6 mo6Var = oo6Var.a;
                if (i == 67 && oo6Var.b.length() == 0) {
                    mo6Var.requestFocus();
                    mo6Var.setSelection(mo6Var.length());
                    mo6Var.dispatchKeyEvent(keyEvent);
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
                    po6 po6Var = this.h2.m0;
                    short s = po6.G0;
                    if (!po6Var.d2(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

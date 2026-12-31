// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ql6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ sl6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ql6(sl6 sl6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = sl6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        sl6 sl6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                m08 m08Var = sl6Var.f;
                if (!z && !sl6Var.b.isFocused()) {
                    f = 0.0f;
                }
                m08Var.b(f, f, true);
                if (z) {
                    sl6Var.n0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                tl6 tl6Var = sl6Var.n0;
                m08 m08Var2 = sl6Var.f;
                if (!z && !sl6Var.a.isFocused()) {
                    f = 0.0f;
                }
                m08Var2.b(f, f, true);
                if (!z) {
                    if (sl6Var.I == 2) {
                        sl6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    tl6Var.c.setEditText(this);
                    tl6Var.c.setDispatchBackWhenEmpty(true);
                    if (sl6Var.I == 2) {
                        sl6Var.setCountryButtonText(rf6.M0(2131742168, null));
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
                sl6 sl6Var = this.h2;
                ql6 ql6Var = sl6Var.a;
                if (i == 67 && sl6Var.b.length() == 0) {
                    ql6Var.requestFocus();
                    ql6Var.setSelection(ql6Var.length());
                    ql6Var.dispatchKeyEvent(keyEvent);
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
                    tl6 tl6Var = this.h2.n0;
                    short s = tl6.G0;
                    if (!tl6Var.d2(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

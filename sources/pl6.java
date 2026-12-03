// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pl6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ sl6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pl6(sl6 sl6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = sl6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        sl6 sl6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                iz7 iz7Var = sl6Var.f;
                if (!z && !sl6Var.b.isFocused()) {
                    f = 0.0f;
                }
                iz7Var.b(f, f, true);
                if (z) {
                    sl6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                tl6 tl6Var = sl6Var.h0;
                iz7 iz7Var2 = sl6Var.f;
                if (!z && !sl6Var.a.isFocused()) {
                    f = 0.0f;
                }
                iz7Var2.b(f, f, true);
                if (!z) {
                    if (sl6Var.F == 2) {
                        sl6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    tl6Var.c.setEditText(this);
                    tl6Var.c.setDispatchBackWhenEmpty(true);
                    if (sl6Var.F == 2) {
                        sl6Var.setCountryButtonText(qf6.M0(2131742400, null));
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
                sl6 sl6Var = this.e2;
                pl6 pl6Var = sl6Var.a;
                if (i == 67 && sl6Var.b.length() == 0) {
                    pl6Var.requestFocus();
                    pl6Var.setSelection(pl6Var.length());
                    pl6Var.dispatchKeyEvent(keyEvent);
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
                    tl6 tl6Var = this.e2.h0;
                    short s = tl6.A0;
                    if (!tl6Var.M1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

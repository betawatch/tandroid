// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ko6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ mo6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ko6(mo6 mo6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = mo6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        mo6 mo6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                b38 b38Var = mo6Var.f;
                if (!z && !mo6Var.b.isFocused()) {
                    f = 0.0f;
                }
                b38Var.b(f, f, true);
                if (z) {
                    mo6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                no6 no6Var = mo6Var.h0;
                b38 b38Var2 = mo6Var.f;
                if (!z && !mo6Var.a.isFocused()) {
                    f = 0.0f;
                }
                b38Var2.b(f, f, true);
                if (!z) {
                    if (mo6Var.F == 2) {
                        mo6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    no6Var.c.setEditText(this);
                    no6Var.c.setDispatchBackWhenEmpty(true);
                    if (mo6Var.F == 2) {
                        mo6Var.setCountryButtonText(ki6.M0(2131742316, null));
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
                mo6 mo6Var = this.e2;
                ko6 ko6Var = mo6Var.a;
                if (i == 67 && mo6Var.b.length() == 0) {
                    ko6Var.requestFocus();
                    ko6Var.setSelection(ko6Var.length());
                    ko6Var.dispatchKeyEvent(keyEvent);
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
                    no6 no6Var = this.e2.h0;
                    short s = no6.C0;
                    if (!no6Var.O1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kn6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ mn6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn6(mn6 mn6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = mn6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        mn6 mn6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                c28 c28Var = mn6Var.f;
                if (!z && !mn6Var.b.isFocused()) {
                    f = 0.0f;
                }
                c28Var.b(f, f, true);
                if (z) {
                    mn6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                nn6 nn6Var = mn6Var.h0;
                c28 c28Var2 = mn6Var.f;
                if (!z && !mn6Var.a.isFocused()) {
                    f = 0.0f;
                }
                c28Var2.b(f, f, true);
                if (!z) {
                    if (mn6Var.F == 2) {
                        mn6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    nn6Var.c.setEditText(this);
                    nn6Var.c.setDispatchBackWhenEmpty(true);
                    if (mn6Var.F == 2) {
                        mn6Var.setCountryButtonText(kh6.M0(2131742350, null));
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
                mn6 mn6Var = this.e2;
                kn6 kn6Var = mn6Var.a;
                if (i == 67 && mn6Var.b.length() == 0) {
                    kn6Var.requestFocus();
                    kn6Var.setSelection(kn6Var.length());
                    kn6Var.dispatchKeyEvent(keyEvent);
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
                    nn6 nn6Var = this.e2.h0;
                    short s = nn6.C0;
                    if (!nn6Var.N1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

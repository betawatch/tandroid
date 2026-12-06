// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class em6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ hm6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ em6(hm6 hm6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = hm6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        hm6 hm6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                x08 x08Var = hm6Var.f;
                if (!z && !hm6Var.b.isFocused()) {
                    f = 0.0f;
                }
                x08Var.b(f, f, true);
                if (z) {
                    hm6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                im6 im6Var = hm6Var.h0;
                x08 x08Var2 = hm6Var.f;
                if (!z && !hm6Var.a.isFocused()) {
                    f = 0.0f;
                }
                x08Var2.b(f, f, true);
                if (!z) {
                    if (hm6Var.F == 2) {
                        hm6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    im6Var.c.setEditText(this);
                    im6Var.c.setDispatchBackWhenEmpty(true);
                    if (hm6Var.F == 2) {
                        hm6Var.setCountryButtonText(fg6.M0(2131742359, null));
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
                hm6 hm6Var = this.e2;
                em6 em6Var = hm6Var.a;
                if (i == 67 && hm6Var.b.length() == 0) {
                    em6Var.requestFocus();
                    em6Var.setSelection(em6Var.length());
                    em6Var.dispatchKeyEvent(keyEvent);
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
                    im6 im6Var = this.e2.h0;
                    short s = im6.A0;
                    if (!im6Var.M1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

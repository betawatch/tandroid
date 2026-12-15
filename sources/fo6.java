// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class fo6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ ho6 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fo6(ho6 ho6Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ho6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        ho6 ho6Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                t28 t28Var = ho6Var.f;
                if (!z && !ho6Var.b.isFocused()) {
                    f = 0.0f;
                }
                t28Var.b(f, f, true);
                if (z) {
                    ho6Var.h0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                io6 io6Var = ho6Var.h0;
                t28 t28Var2 = ho6Var.f;
                if (!z && !ho6Var.a.isFocused()) {
                    f = 0.0f;
                }
                t28Var2.b(f, f, true);
                if (!z) {
                    if (ho6Var.F == 2) {
                        ho6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    io6Var.c.setEditText(this);
                    io6Var.c.setDispatchBackWhenEmpty(true);
                    if (ho6Var.F == 2) {
                        ho6Var.setCountryButtonText(fi6.M0(2131742316, null));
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
                ho6 ho6Var = this.e2;
                fo6 fo6Var = ho6Var.a;
                if (i == 67 && ho6Var.b.length() == 0) {
                    fo6Var.requestFocus();
                    fo6Var.setSelection(fo6Var.length());
                    fo6Var.dispatchKeyEvent(keyEvent);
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
                    io6 io6Var = this.e2.h0;
                    short s = io6.C0;
                    if (!io6Var.O1(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

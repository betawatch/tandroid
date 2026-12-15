// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ds7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ es7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ds7(es7 es7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = es7Var;
    }

    @Override // pm5, org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(cyb.v0(null, cyb.B6, false));
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.d2;
        float f = 1.0f;
        es7 es7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                x28 x28Var = es7Var.o1;
                if (!z && !es7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                x28Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                x28 x28Var2 = es7Var.o1;
                if (!z && !es7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                x28Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    es7 es7Var = this.e2;
                    if (es7Var.F1.length() == 0) {
                        es7Var.D1.requestFocus();
                        ds7 ds7Var = es7Var.D1;
                        ds7Var.setSelection(ds7Var.length());
                        es7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

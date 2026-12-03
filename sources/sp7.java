// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sp7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ tp7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sp7(tp7 tp7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = tp7Var;
    }

    @Override // zj5, org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(wtb.w0(null, wtb.H6, false));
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
        tp7 tp7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                hz7 hz7Var = tp7Var.o1;
                if (!z && !tp7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                hz7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                hz7 hz7Var2 = tp7Var.o1;
                if (!z && !tp7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                hz7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    tp7 tp7Var = this.e2;
                    if (tp7Var.F1.length() == 0) {
                        tp7Var.D1.requestFocus();
                        sp7 sp7Var = tp7Var.D1;
                        sp7Var.setSelection(sp7Var.length());
                        tp7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

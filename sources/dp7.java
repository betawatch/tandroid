// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dp7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ ep7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dp7(ep7 ep7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = ep7Var;
    }

    @Override // gj5, org.telegram.ui.Components.EditTextBoldCursor, kv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(ctb.w0(null, ctb.H6, false));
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
        ep7 ep7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                ry7 ry7Var = ep7Var.o1;
                if (!z && !ep7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                ry7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                ry7 ry7Var2 = ep7Var.o1;
                if (!z && !ep7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                ry7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    ep7 ep7Var = this.e2;
                    if (ep7Var.F1.length() == 0) {
                        ep7Var.D1.requestFocus();
                        dp7 dp7Var = ep7Var.D1;
                        dp7Var.setSelection(dp7Var.length());
                        ep7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gs7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ hs7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gs7(hs7 hs7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = hs7Var;
    }

    @Override // sm5, org.telegram.ui.Components.EditTextBoldCursor, cx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(gyb.v0(null, gyb.B6, false));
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
        hs7 hs7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                b38 b38Var = hs7Var.o1;
                if (!z && !hs7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                b38Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                b38 b38Var2 = hs7Var.o1;
                if (!z && !hs7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                b38Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    hs7 hs7Var = this.e2;
                    if (hs7Var.F1.length() == 0) {
                        hs7Var.D1.requestFocus();
                        gs7 gs7Var = hs7Var.D1;
                        gs7Var.setSelection(gs7Var.length());
                        hs7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

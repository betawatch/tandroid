// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ks7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ ls7 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ks7(ls7 ls7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = ls7Var;
    }

    @Override // tm5, org.telegram.ui.Components.EditTextBoldCursor, rx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(aje.v0(null, aje.B6, false));
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        ls7 ls7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                f38 f38Var = ls7Var.r1;
                if (!z && !ls7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                f38Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                f38 f38Var2 = ls7Var.r1;
                if (!z && !ls7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                f38Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    ls7 ls7Var = this.h2;
                    if (ls7Var.I1.length() == 0) {
                        ls7Var.G1.requestFocus();
                        ks7 ks7Var = ls7Var.G1;
                        ks7Var.setSelection(ks7Var.length());
                        ls7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

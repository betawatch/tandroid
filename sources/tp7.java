// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class tp7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ up7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tp7(up7 up7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = up7Var;
    }

    @Override // ak5, org.telegram.ui.Components.EditTextBoldCursor, dw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(xtb.w0(null, xtb.H6, false));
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
        up7 up7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                iz7 iz7Var = up7Var.o1;
                if (!z && !up7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                iz7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                iz7 iz7Var2 = up7Var.o1;
                if (!z && !up7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                iz7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    up7 up7Var = this.e2;
                    if (up7Var.F1.length() == 0) {
                        up7Var.D1.requestFocus();
                        tp7 tp7Var = up7Var.D1;
                        tp7Var.setSelection(tp7Var.length());
                        up7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class iy7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ jy7 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iy7(jy7 jy7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = jy7Var;
    }

    @Override // kr5, org.telegram.ui.Components.EditTextBoldCursor, pz3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(j6c.v0(null, j6c.B6, false));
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
        jy7 jy7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                l98 l98Var = jy7Var.r1;
                if (!z && !jy7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                l98Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                l98 l98Var2 = jy7Var.r1;
                if (!z && !jy7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                l98Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    jy7 jy7Var = this.h2;
                    if (jy7Var.I1.length() == 0) {
                        jy7Var.G1.requestFocus();
                        iy7 iy7Var = jy7Var.G1;
                        iy7Var.setSelection(iy7Var.length());
                        jy7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

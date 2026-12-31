// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jp7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ kp7 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp7(kp7 kp7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = kp7Var;
    }

    @Override // rj5, org.telegram.ui.Components.EditTextBoldCursor, bw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(ave.v0(null, ave.B6, false));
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
        kp7 kp7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                m08 m08Var = kp7Var.r1;
                if (!z && !kp7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                m08Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                m08 m08Var2 = kp7Var.r1;
                if (!z && !kp7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                m08Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    kp7 kp7Var = this.h2;
                    if (kp7Var.I1.length() == 0) {
                        kp7Var.G1.requestFocus();
                        jp7 jp7Var = kp7Var.G1;
                        jp7Var.setSelection(jp7Var.length());
                        kp7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

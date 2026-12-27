// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cz7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ dz7 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz7(dz7 dz7Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = dz7Var;
    }

    @Override // gs5, org.telegram.ui.Components.EditTextBoldCursor, r04, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.g2) {
            case 1:
                this.Q1.setColor(fqd.v0(null, fqd.B6, false));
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
        dz7 dz7Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                y98 y98Var = dz7Var.r1;
                if (!z && !dz7Var.I1.isFocused()) {
                    f = 0.0f;
                }
                y98Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                y98 y98Var2 = dz7Var.r1;
                if (!z && !dz7Var.G1.isFocused()) {
                    f = 0.0f;
                }
                y98Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                if (i == 67) {
                    dz7 dz7Var = this.h2;
                    if (dz7Var.I1.length() == 0) {
                        dz7Var.G1.requestFocus();
                        cz7 cz7Var = dz7Var.G1;
                        cz7Var.setSelection(cz7Var.length());
                        dz7Var.G1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

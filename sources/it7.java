// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class it7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ jt7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ it7(jt7 jt7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = jt7Var;
    }

    @Override // dn5, org.telegram.ui.Components.EditTextBoldCursor, ex3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(p0c.v0(null, p0c.B6, false));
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
        jt7 jt7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                n48 n48Var = jt7Var.o1;
                if (!z && !jt7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                n48Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                n48 n48Var2 = jt7Var.o1;
                if (!z && !jt7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                n48Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    jt7 jt7Var = this.e2;
                    if (jt7Var.F1.length() == 0) {
                        jt7Var.D1.requestFocus();
                        it7 it7Var = jt7Var.D1;
                        it7Var.setSelection(it7Var.length());
                        jt7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class do7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ eo7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ do7(eo7 eo7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = eo7Var;
    }

    @Override // ii5, org.telegram.ui.Components.EditTextBoldCursor, pu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(xrb.w0(null, xrb.H6, false));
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
        eo7 eo7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                nx7 nx7Var = eo7Var.s1;
                if (!z && !eo7Var.J1.isFocused()) {
                    f = 0.0f;
                }
                nx7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                nx7 nx7Var2 = eo7Var.s1;
                if (!z && !eo7Var.H1.isFocused()) {
                    f = 0.0f;
                }
                nx7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    eo7 eo7Var = this.e2;
                    if (eo7Var.J1.length() == 0) {
                        eo7Var.H1.requestFocus();
                        do7 do7Var = eo7Var.H1;
                        do7Var.setSelection(do7Var.length());
                        eo7Var.H1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

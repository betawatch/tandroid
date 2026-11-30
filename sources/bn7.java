// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bn7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ cn7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bn7(cn7 cn7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = cn7Var;
    }

    @Override // eh5, org.telegram.ui.Components.EditTextBoldCursor, lu3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(pqb.w0(null, pqb.H6, false));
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
        cn7 cn7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                hw7 hw7Var = cn7Var.s1;
                if (!z && !cn7Var.J1.isFocused()) {
                    f = 0.0f;
                }
                hw7Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                hw7 hw7Var2 = cn7Var.s1;
                if (!z && !cn7Var.H1.isFocused()) {
                    f = 0.0f;
                }
                hw7Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    cn7 cn7Var = this.e2;
                    if (cn7Var.J1.length() == 0) {
                        cn7Var.H1.requestFocus();
                        bn7 bn7Var = cn7Var.H1;
                        bn7Var.setSelection(bn7Var.length());
                        cn7Var.H1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

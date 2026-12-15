// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class as7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ bs7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ as7(bs7 bs7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = bs7Var;
    }

    @Override // nm5, org.telegram.ui.Components.EditTextBoldCursor, zw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(vxb.v0(null, vxb.B6, false));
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
        bs7 bs7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                t28 t28Var = bs7Var.o1;
                if (!z && !bs7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                t28Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                t28 t28Var2 = bs7Var.o1;
                if (!z && !bs7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                t28Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    bs7 bs7Var = this.e2;
                    if (bs7Var.F1.length() == 0) {
                        bs7Var.D1.requestFocus();
                        as7 as7Var = bs7Var.D1;
                        as7Var.setSelection(as7Var.length());
                        bs7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

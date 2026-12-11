// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class er7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ fr7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er7(fr7 fr7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = fr7Var;
    }

    @Override // sl5, org.telegram.ui.Components.EditTextBoldCursor, mw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(jwb.x0(null, jwb.H6, false));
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
        fr7 fr7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                r18 r18Var = fr7Var.o1;
                if (!z && !fr7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                r18Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                r18 r18Var2 = fr7Var.o1;
                if (!z && !fr7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                r18Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    fr7 fr7Var = this.e2;
                    if (fr7Var.F1.length() == 0) {
                        fr7Var.D1.requestFocus();
                        er7 er7Var = fr7Var.D1;
                        er7Var.setSelection(er7Var.length());
                        fr7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

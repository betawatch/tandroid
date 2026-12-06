// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.KeyEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jq7 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte d2;
    public final /* synthetic */ kq7 e2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq7(kq7 kq7Var, Context context, byte b) {
        super(context);
        this.d2 = b;
        this.e2 = kq7Var;
    }

    @Override // pk5, org.telegram.ui.Components.EditTextBoldCursor, jw3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.d2) {
            case 1:
                this.N1.setColor(svb.x0(null, svb.H6, false));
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
        kq7 kq7Var = this.e2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                x08 x08Var = kq7Var.o1;
                if (!z && !kq7Var.F1.isFocused()) {
                    f = 0.0f;
                }
                x08Var.b(f, f, true);
                break;
            default:
                super.onFocusChanged(z, i, rect);
                x08 x08Var2 = kq7Var.o1;
                if (!z && !kq7Var.D1.isFocused()) {
                    f = 0.0f;
                }
                x08Var2.b(f, f, true);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.d2) {
            case 1:
                if (i == 67) {
                    kq7 kq7Var = this.e2;
                    if (kq7Var.F1.length() == 0) {
                        kq7Var.D1.requestFocus();
                        jq7 jq7Var = kq7Var.D1;
                        jq7Var.setSelection(jq7Var.length());
                        kq7Var.D1.dispatchKeyEvent(keyEvent);
                    }
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }
}

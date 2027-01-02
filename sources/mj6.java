// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mj6 extends AnimatedPhoneNumberEditText {
    public final /* synthetic */ byte g2;
    public final /* synthetic */ oj6 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj6(oj6 oj6Var, Context context, byte b) {
        super(context);
        this.g2 = b;
        this.h2 = oj6Var;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        byte b = this.g2;
        float f = 1.0f;
        oj6 oj6Var = this.h2;
        switch (b) {
            case 0:
                super.onFocusChanged(z, i, rect);
                wx7 wx7Var = oj6Var.f;
                if (!z && !oj6Var.b.isFocused()) {
                    f = 0.0f;
                }
                wx7Var.b(f, f, true);
                if (z) {
                    oj6Var.n0.c.setEditText(this);
                    break;
                }
                break;
            default:
                super.onFocusChanged(z, i, rect);
                pj6 pj6Var = oj6Var.n0;
                wx7 wx7Var2 = oj6Var.f;
                if (!z && !oj6Var.a.isFocused()) {
                    f = 0.0f;
                }
                wx7Var2.b(f, f, true);
                if (!z) {
                    if (oj6Var.I == 2) {
                        oj6Var.setCountryButtonText(null);
                        break;
                    }
                } else {
                    pj6Var.c.setEditText(this);
                    pj6Var.c.setDispatchBackWhenEmpty(true);
                    if (oj6Var.I == 2) {
                        oj6Var.setCountryButtonText(md6.M0(2131742106, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        switch (this.g2) {
            case 1:
                oj6 oj6Var = this.h2;
                mj6 mj6Var = oj6Var.a;
                if (i == 67 && oj6Var.b.length() == 0) {
                    mj6Var.requestFocus();
                    mj6Var.setSelection(mj6Var.length());
                    mj6Var.dispatchKeyEvent(keyEvent);
                }
                return super.onKeyDown(i, keyEvent);
            default:
                return super.onKeyDown(i, keyEvent);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g2) {
            case 1:
                if (motionEvent.getAction() == 0) {
                    pj6 pj6Var = this.h2.n0;
                    short s = pj6.G0;
                    if (!pj6Var.d2(this)) {
                        clearFocus();
                        requestFocus();
                    }
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}

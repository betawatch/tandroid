// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rw3 extends jw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ xw3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw3(xw3 xw3Var, Context context, iwb iwbVar, int i) {
        super(context, iwbVar);
        this.h2 = xw3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // jw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // ow3
    public final int e() {
        return this.h2.i();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final int getActionModeStyle() {
        int i = this.g2;
        if (i == 2 || i == 3) {
            return 2;
        }
        return super.getActionModeStyle();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        xw3 xw3Var = this.h2;
        if (xw3Var.a()) {
            kw1.E6(menu, null, xw3Var.L == 3, true, true, true);
        } else {
            xw3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        xw3 xw3Var = this.h2;
        ww3 ww3Var = xw3Var.Q;
        if (ww3Var != null) {
            xw3Var.w = z && ((f32) ((oo6) ww3Var).a).G;
            if (z) {
                return;
            }
            xw3Var.e();
        }
    }

    @Override // ow3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        xw3 xw3Var = this.h2;
        bj9 bj9Var = xw3Var.c;
        if (bj9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (xw3Var.a() && z2) {
                vcf.b();
                z = true;
            }
            if (xw3Var.n != z) {
                xw3Var.n = z;
                if (z) {
                    this.f2 = bj9Var.d;
                    bj9Var.a(R.drawable.msg_edit, true);
                } else {
                    bj9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        sw3 sw3Var;
        xw3 xw3Var = this.h2;
        if (xw3Var.e && motionEvent.getAction() == 0) {
            xw3Var.x();
            if (!xw3Var.y || (sw3Var = xw3Var.d) == null) {
                xw3Var.B(bm.D ? 0 : 2);
            } else {
                sw3Var.r(false);
                xw3Var.y = false;
                xw3Var.m(true);
                bm.H3(this);
            }
            xw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!bm.H3(this)) {
                clearFocus();
                requestFocus();
            }
            if (!isFocused) {
                setSelection(getText().length());
            }
        }
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            mf4.g(e, true);
            return false;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (this.h2.w(i2)) {
            super.scrollTo(i, i2);
        }
    }
}

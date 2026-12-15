// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ex3 extends xw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ lx3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex3(lx3 lx3Var, Context context, yxb yxbVar, int i) {
        super(context, yxbVar);
        this.h2 = lx3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // xw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // bx3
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
        lx3 lx3Var = this.h2;
        if (lx3Var.a()) {
            gw1.D6(menu, null, lx3Var.L == 3, true, true, true);
        } else {
            lx3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        lx3 lx3Var = this.h2;
        kx3 kx3Var = lx3Var.Q;
        if (kx3Var != null) {
            lx3Var.w = z && ((b32) ((akd) kx3Var).a).G;
            if (z) {
                return;
            }
            lx3Var.e();
        }
    }

    @Override // bx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        lx3 lx3Var = this.h2;
        xj9 xj9Var = lx3Var.c;
        if (xj9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (lx3Var.a() && z2) {
                ref.b();
                z = true;
            }
            if (lx3Var.n != z) {
                lx3Var.n = z;
                if (z) {
                    this.f2 = xj9Var.d;
                    xj9Var.a(R.drawable.msg_edit, true);
                } else {
                    xj9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fx3 fx3Var;
        lx3 lx3Var = this.h2;
        if (lx3Var.e && motionEvent.getAction() == 0) {
            lx3Var.x();
            if (!lx3Var.y || (fx3Var = lx3Var.d) == null) {
                lx3Var.B(bm.D ? 0 : 2);
            } else {
                fx3Var.r(false);
                lx3Var.y = false;
                lx3Var.m(true);
                bm.H3(this);
            }
            lx3Var.z();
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
            bg4.g(e, true);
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

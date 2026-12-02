// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class mv3 extends fv3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ tv3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv3(tv3 tv3Var, Context context, atb atbVar, int i) {
        super(context, atbVar);
        this.h2 = tv3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // fv3
    public final void G(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // jv3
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
        tv3 tv3Var = this.h2;
        if (tv3Var.a()) {
            ov1.E6(menu, null, tv3Var.L == 3, true, true, true);
        } else {
            tv3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        tv3 tv3Var = this.h2;
        sv3 sv3Var = tv3Var.Q;
        if (sv3Var != null) {
            tv3Var.w = z && ((j22) ((sed) sv3Var).a).G;
            if (z) {
                return;
            }
            tv3Var.e();
        }
    }

    @Override // jv3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        tv3 tv3Var = this.h2;
        sf9 sf9Var = tv3Var.c;
        if (sf9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (tv3Var.a() && z2) {
                d9f.b();
                z = true;
            }
            if (tv3Var.n != z) {
                tv3Var.n = z;
                if (z) {
                    this.f2 = sf9Var.d;
                    sf9Var.a(R.drawable.msg_edit, true);
                } else {
                    sf9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nv3 nv3Var;
        tv3 tv3Var = this.h2;
        if (tv3Var.e && motionEvent.getAction() == 0) {
            tv3Var.x();
            if (!tv3Var.y || (nv3Var = tv3Var.d) == null) {
                tv3Var.B(gl.D ? 0 : 2);
            } else {
                nv3Var.r(false);
                tv3Var.y = false;
                tv3Var.m(true);
                gl.F3(this);
            }
            tv3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!gl.F3(this)) {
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
            zd4.g(e, true);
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

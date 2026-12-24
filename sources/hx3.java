// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class hx3 extends zw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ nx3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx3(nx3 nx3Var, Context context, k0c k0cVar, int i) {
        super(context, k0cVar);
        this.h2 = nx3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // zw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // ex3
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
        nx3 nx3Var = this.h2;
        if (nx3Var.a()) {
            zv1.D6(menu, null, nx3Var.L == 3, true, true, true);
        } else {
            nx3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        nx3 nx3Var = this.h2;
        mx3 mx3Var = nx3Var.Q;
        if (mx3Var != null) {
            nx3Var.w = z && ((u22) ((mnd) mx3Var).b).G;
            if (z) {
                return;
            }
            nx3Var.e();
        }
    }

    @Override // ex3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        nx3 nx3Var = this.h2;
        vl9 vl9Var = nx3Var.c;
        if (vl9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (nx3Var.a() && z2) {
                bif.b();
                z = true;
            }
            if (nx3Var.n != z) {
                nx3Var.n = z;
                if (z) {
                    this.f2 = vl9Var.d;
                    vl9Var.a(R.drawable.msg_edit, true);
                } else {
                    vl9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ix3 ix3Var;
        nx3 nx3Var = this.h2;
        if (nx3Var.e && motionEvent.getAction() == 0) {
            nx3Var.x();
            if (!nx3Var.y || (ix3Var = nx3Var.d) == null) {
                nx3Var.B(bm.D ? 0 : 2);
            } else {
                ix3Var.r(false);
                nx3Var.y = false;
                nx3Var.m(true);
                bm.I3(this);
            }
            nx3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!bm.I3(this)) {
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
            zf4.g(e, true);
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

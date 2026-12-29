// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ux3 extends ox3 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ ay3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux3(ay3 ay3Var, Context context, ule uleVar, int i) {
        super(context, uleVar);
        this.k2 = ay3Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // ox3
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // sx3
    public final int e() {
        return this.k2.i();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final int getActionModeStyle() {
        int i = this.j2;
        if (i == 2 || i == 3) {
            return 2;
        }
        return super.getActionModeStyle();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
        ay3 ay3Var = this.k2;
        if (ay3Var.a()) {
            yv1.M6(menu, null, ay3Var.O == 3, true, true, true);
        } else {
            ay3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        ay3 ay3Var = this.k2;
        zx3 zx3Var = ay3Var.T;
        if (zx3Var != null) {
            ay3Var.w = z && ((w22) ((kq6) zx3Var).b).J;
            if (z) {
                return;
            }
            ay3Var.e();
        }
    }

    @Override // sx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        ay3 ay3Var = this.k2;
        xk9 xk9Var = ay3Var.c;
        if (xk9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (ay3Var.a() && z2) {
                n6i.b();
                z = true;
            }
            if (ay3Var.n != z) {
                ay3Var.n = z;
                if (z) {
                    this.i2 = xk9Var.d;
                    xk9Var.a(R.drawable.msg_edit, true);
                } else {
                    xk9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vx3 vx3Var;
        ay3 ay3Var = this.k2;
        if (ay3Var.e && motionEvent.getAction() == 0) {
            ay3Var.x();
            if (!ay3Var.y || (vx3Var = ay3Var.d) == null) {
                ay3Var.B(nm.D ? 0 : 2);
            } else {
                vx3Var.r(false);
                ay3Var.y = false;
                ay3Var.m(true);
                nm.J3(this);
            }
            ay3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!nm.J3(this)) {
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
            ug4.g(e, true);
            return false;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (this.k2.w(i2)) {
            super.scrollTo(i, i2);
        }
    }
}

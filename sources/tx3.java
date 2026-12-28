// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tx3 extends nx3 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ zx3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx3(zx3 zx3Var, Context context, wie wieVar, int i) {
        super(context, wieVar);
        this.k2 = zx3Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // nx3
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // rx3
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
        zx3 zx3Var = this.k2;
        if (zx3Var.a()) {
            yv1.M6(menu, null, zx3Var.O == 3, true, true, true);
        } else {
            zx3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        zx3 zx3Var = this.k2;
        yx3 yx3Var = zx3Var.T;
        if (yx3Var != null) {
            zx3Var.w = z && ((v22) ((pp6) yx3Var).b).J;
            if (z) {
                return;
            }
            zx3Var.e();
        }
    }

    @Override // rx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        zx3 zx3Var = this.k2;
        fj9 fj9Var = zx3Var.c;
        if (fj9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (zx3Var.a() && z2) {
                v2i.b();
                z = true;
            }
            if (zx3Var.n != z) {
                zx3Var.n = z;
                if (z) {
                    this.i2 = fj9Var.d;
                    fj9Var.a(R.drawable.msg_edit, true);
                } else {
                    fj9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ux3 ux3Var;
        zx3 zx3Var = this.k2;
        if (zx3Var.e && motionEvent.getAction() == 0) {
            zx3Var.x();
            if (!zx3Var.y || (ux3Var = zx3Var.d) == null) {
                zx3Var.B(nm.D ? 0 : 2);
            } else {
                ux3Var.r(false);
                zx3Var.y = false;
                zx3Var.m(true);
                nm.J3(this);
            }
            zx3Var.z();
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
            tg4.g(e, true);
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

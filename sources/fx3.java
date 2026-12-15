// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fx3 extends yw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ mx3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx3(mx3 mx3Var, Context context, cyb cybVar, int i) {
        super(context, cybVar);
        this.h2 = mx3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // yw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // cx3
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
        mx3 mx3Var = this.h2;
        if (mx3Var.a()) {
            gw1.D6(menu, null, mx3Var.L == 3, true, true, true);
        } else {
            mx3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        mx3 mx3Var = this.h2;
        lx3 lx3Var = mx3Var.Q;
        if (lx3Var != null) {
            mx3Var.w = z && ((b32) ((ekd) lx3Var).a).G;
            if (z) {
                return;
            }
            mx3Var.e();
        }
    }

    @Override // cx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        mx3 mx3Var = this.h2;
        ak9 ak9Var = mx3Var.c;
        if (ak9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (mx3Var.a() && z2) {
                vef.b();
                z = true;
            }
            if (mx3Var.n != z) {
                mx3Var.n = z;
                if (z) {
                    this.f2 = ak9Var.d;
                    ak9Var.a(R.drawable.msg_edit, true);
                } else {
                    ak9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gx3 gx3Var;
        mx3 mx3Var = this.h2;
        if (mx3Var.e && motionEvent.getAction() == 0) {
            mx3Var.x();
            if (!mx3Var.y || (gx3Var = mx3Var.d) == null) {
                mx3Var.B(bm.D ? 0 : 2);
            } else {
                gx3Var.r(false);
                mx3Var.y = false;
                mx3Var.m(true);
                bm.H3(this);
            }
            mx3Var.z();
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
            cg4.g(e, true);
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

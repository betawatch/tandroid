// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class pw3 extends hw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ vw3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw3(vw3 vw3Var, Context context, ewb ewbVar, int i) {
        super(context, ewbVar);
        this.h2 = vw3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // hw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // mw3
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
        vw3 vw3Var = this.h2;
        if (vw3Var.a()) {
            hw1.F6(menu, null, vw3Var.L == 3, true, true, true);
        } else {
            vw3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        vw3 vw3Var = this.h2;
        uw3 uw3Var = vw3Var.Q;
        if (uw3Var != null) {
            vw3Var.w = z && ((b32) ((xhd) uw3Var).a).G;
            if (z) {
                return;
            }
            vw3Var.e();
        }
    }

    @Override // mw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        vw3 vw3Var = this.h2;
        si9 si9Var = vw3Var.c;
        if (si9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (vw3Var.a() && z2) {
                ncf.b();
                z = true;
            }
            if (vw3Var.n != z) {
                vw3Var.n = z;
                if (z) {
                    this.f2 = si9Var.d;
                    si9Var.a(R.drawable.msg_edit, true);
                } else {
                    si9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        qw3 qw3Var;
        vw3 vw3Var = this.h2;
        if (vw3Var.e && motionEvent.getAction() == 0) {
            vw3Var.x();
            if (!vw3Var.y || (qw3Var = vw3Var.d) == null) {
                vw3Var.B(am.D ? 0 : 2);
            } else {
                qw3Var.s(false);
                vw3Var.y = false;
                vw3Var.m(true);
                am.H3(this);
            }
            vw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!am.H3(this)) {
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
            lf4.g(e, true);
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

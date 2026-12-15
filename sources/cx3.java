// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class cx3 extends vw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ jx3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cx3(jx3 jx3Var, Context context, rxb rxbVar, int i) {
        super(context, rxbVar);
        this.h2 = jx3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // vw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // zw3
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
        jx3 jx3Var = this.h2;
        if (jx3Var.a()) {
            gw1.D6(menu, null, jx3Var.L == 3, true, true, true);
        } else {
            jx3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        jx3 jx3Var = this.h2;
        ix3 ix3Var = jx3Var.Q;
        if (ix3Var != null) {
            jx3Var.w = z && ((b32) ((rjd) ix3Var).a).G;
            if (z) {
                return;
            }
            jx3Var.e();
        }
    }

    @Override // zw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        jx3 jx3Var = this.h2;
        uj9 uj9Var = jx3Var.c;
        if (uj9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (jx3Var.a() && z2) {
                hef.b();
                z = true;
            }
            if (jx3Var.n != z) {
                jx3Var.n = z;
                if (z) {
                    this.f2 = uj9Var.d;
                    uj9Var.a(R.drawable.msg_edit, true);
                } else {
                    uj9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dx3 dx3Var;
        jx3 jx3Var = this.h2;
        if (jx3Var.e && motionEvent.getAction() == 0) {
            jx3Var.x();
            if (!jx3Var.y || (dx3Var = jx3Var.d) == null) {
                jx3Var.B(bm.D ? 0 : 2);
            } else {
                dx3Var.r(false);
                jx3Var.y = false;
                jx3Var.m(true);
                bm.H3(this);
            }
            jx3Var.z();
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

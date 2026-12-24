// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a14 extends t04 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ g14 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a14(g14 g14Var, Context context, h8c h8cVar, int i) {
        super(context, h8cVar);
        this.k2 = g14Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // t04
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // x04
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
        g14 g14Var = this.k2;
        if (g14Var.a()) {
            yx1.L6(menu, null, g14Var.O == 3, true, true, true);
        } else {
            g14Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        g14 g14Var = this.k2;
        f14 f14Var = g14Var.T;
        if (f14Var != null) {
            g14Var.w = z && ((a52) ((fxd) f14Var).b).J;
            if (z) {
                return;
            }
            g14Var.e();
        }
    }

    @Override // x04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        g14 g14Var = this.k2;
        ps9 ps9Var = g14Var.c;
        if (ps9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (g14Var.a() && z2) {
                esf.b();
                z = true;
            }
            if (g14Var.n != z) {
                g14Var.n = z;
                if (z) {
                    this.i2 = ps9Var.d;
                    ps9Var.a(R.drawable.msg_edit, true);
                } else {
                    ps9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b14 b14Var;
        g14 g14Var = this.k2;
        if (g14Var.e && motionEvent.getAction() == 0) {
            g14Var.x();
            if (!g14Var.y || (b14Var = g14Var.d) == null) {
                g14Var.B(cn.D ? 0 : 2);
            } else {
                b14Var.r(false);
                g14Var.y = false;
                g14Var.m(true);
                cn.I3(this);
            }
            g14Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!cn.I3(this)) {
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
            tk4.g(e, true);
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

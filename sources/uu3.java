// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uu3 extends ou3 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ zu3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uu3(zu3 zu3Var, Context context, ave aveVar, int i) {
        super(context, aveVar);
        this.k2 = zu3Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // ou3
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // su3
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
        zu3 zu3Var = this.k2;
        if (zu3Var.a()) {
            ku1.M6(menu, null, zu3Var.O == 3, true, true, true);
        } else {
            zu3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        zu3 zu3Var = this.k2;
        yu3 yu3Var = zu3Var.T;
        if (yu3Var != null) {
            zu3Var.w = z && ((f12) ((mm9) yu3Var).b).J;
            if (z) {
                return;
            }
            zu3Var.e();
        }
    }

    @Override // su3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        zu3 zu3Var = this.k2;
        tb9 tb9Var = zu3Var.c;
        if (tb9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (zu3Var.a() && z2) {
                dgi.b();
                z = true;
            }
            if (zu3Var.n != z) {
                zu3Var.n = z;
                if (z) {
                    this.i2 = tb9Var.d;
                    tb9Var.a(R.drawable.msg_edit, true);
                } else {
                    tb9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vu3 vu3Var;
        zu3 zu3Var = this.k2;
        if (zu3Var.e && motionEvent.getAction() == 0) {
            zu3Var.x();
            if (!zu3Var.y || (vu3Var = zu3Var.d) == null) {
                zu3Var.B(pm.D ? 0 : 2);
            } else {
                vu3Var.r(false);
                zu3Var.y = false;
                zu3Var.m(true);
                pm.J3(this);
            }
            zu3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!pm.J3(this)) {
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
            xc4.g(e, true);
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

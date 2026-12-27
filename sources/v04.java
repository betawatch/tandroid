// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class v04 extends o04 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ b14 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(b14 b14Var, Context context, krd krdVar, int i) {
        super(context, krdVar);
        this.k2 = b14Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // o04
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // s04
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
        b14 b14Var = this.k2;
        if (b14Var.a()) {
            rx1.M6(menu, null, b14Var.O == 3, true, true, true);
        } else {
            b14Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        b14 b14Var = this.k2;
        a14 a14Var = b14Var.T;
        if (a14Var != null) {
            b14Var.w = z && ((t42) ((mgf) a14Var).b).J;
            if (z) {
                return;
            }
            b14Var.e();
        }
    }

    @Override // s04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        b14 b14Var = this.k2;
        js9 js9Var = b14Var.c;
        if (js9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (b14Var.a() && z2) {
                ach.b();
                z = true;
            }
            if (b14Var.n != z) {
                b14Var.n = z;
                if (z) {
                    this.i2 = js9Var.d;
                    js9Var.a(R.drawable.msg_edit, true);
                } else {
                    js9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w04 w04Var;
        b14 b14Var = this.k2;
        if (b14Var.e && motionEvent.getAction() == 0) {
            b14Var.x();
            if (!b14Var.y || (w04Var = b14Var.d) == null) {
                b14Var.B(an.D ? 0 : 2);
            } else {
                w04Var.r(false);
                b14Var.y = false;
                b14Var.m(true);
                an.J3(this);
            }
            b14Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!an.J3(this)) {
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
            mk4.g(e, true);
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

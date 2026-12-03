// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class hw3 extends aw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ ow3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw3(ow3 ow3Var, Context context, stb stbVar, int i) {
        super(context, stbVar);
        this.h2 = ow3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // aw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // ew3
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
        ow3 ow3Var = this.h2;
        if (ow3Var.a()) {
            cw1.E6(menu, null, ow3Var.L == 3, true, true, true);
        } else {
            ow3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        ow3 ow3Var = this.h2;
        nw3 nw3Var = ow3Var.Q;
        if (nw3Var != null) {
            ow3Var.w = z && ((x22) ((rfd) nw3Var).a).G;
            if (z) {
                return;
            }
            ow3Var.e();
        }
    }

    @Override // ew3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        ow3 ow3Var = this.h2;
        ig9 ig9Var = ow3Var.c;
        if (ig9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (ow3Var.a() && z2) {
                caf.b();
                z = true;
            }
            if (ow3Var.n != z) {
                ow3Var.n = z;
                if (z) {
                    this.f2 = ig9Var.d;
                    ig9Var.a(R.drawable.msg_edit, true);
                } else {
                    ig9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iw3 iw3Var;
        ow3 ow3Var = this.h2;
        if (ow3Var.e && motionEvent.getAction() == 0) {
            ow3Var.x();
            if (!ow3Var.y || (iw3Var = ow3Var.d) == null) {
                ow3Var.B(pl.D ? 0 : 2);
            } else {
                iw3Var.r(false);
                ow3Var.y = false;
                ow3Var.m(true);
                pl.G3(this);
            }
            ow3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!pl.G3(this)) {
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
            ve4.g(e, true);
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

// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qu3 extends lu3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ vu3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu3(vu3 vu3Var, Context context, trb trbVar, int i) {
        super(context, trbVar);
        this.h2 = vu3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // lu3
    public final void G(int i, int i2) {
        this.h2.q(i, i2);
    }

    @Override // pu3
    public final int e() {
        return this.h2.h();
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
        vu3 vu3Var = this.h2;
        if (vu3Var.a()) {
            cv1.D6(menu, null, vu3Var.M == 3, true, true, true);
        } else {
            vu3Var.i(actionMode, menu);
        }
    }

    @Override // pu3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        vu3 vu3Var = this.h2;
        ne9 ne9Var = vu3Var.c;
        if (ne9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (vu3Var.a() && z2) {
                x7f.b();
                z = true;
            }
            if (vu3Var.n != z) {
                vu3Var.n = z;
                if (z) {
                    this.f2 = ne9Var.d;
                    ne9Var.a(R.drawable.msg_edit, true);
                } else {
                    ne9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ru3 ru3Var;
        vu3 vu3Var = this.h2;
        if (vu3Var.e && motionEvent.getAction() == 0) {
            vu3Var.u();
            if (!vu3Var.y || (ru3Var = vu3Var.d) == null) {
                vu3Var.x(hl.D ? 0 : 2);
            } else {
                ru3Var.r(false);
                vu3Var.y = false;
                vu3Var.k(true);
                hl.F3(this);
            }
            vu3Var.v();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!hl.F3(this)) {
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
            ed4.g(e, true);
            return false;
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i, int i2) {
        if (this.h2.t(i2)) {
            super.scrollTo(i, i2);
        }
    }
}

// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class u04 extends n04 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ a14 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u04(a14 a14Var, Context context, bqd bqdVar, int i) {
        super(context, bqdVar);
        this.k2 = a14Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // n04
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // r04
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
        a14 a14Var = this.k2;
        if (a14Var.a()) {
            qx1.M6(menu, null, a14Var.O == 3, true, true, true);
        } else {
            a14Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        a14 a14Var = this.k2;
        z04 z04Var = a14Var.T;
        if (z04Var != null) {
            a14Var.w = z && ((s42) ((xef) z04Var).b).J;
            if (z) {
                return;
            }
            a14Var.e();
        }
    }

    @Override // r04, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        a14 a14Var = this.k2;
        kr9 kr9Var = a14Var.c;
        if (kr9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (a14Var.a() && z2) {
                mah.b();
                z = true;
            }
            if (a14Var.n != z) {
                a14Var.n = z;
                if (z) {
                    this.i2 = kr9Var.d;
                    kr9Var.a(R.drawable.msg_edit, true);
                } else {
                    kr9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v04 v04Var;
        a14 a14Var = this.k2;
        if (a14Var.e && motionEvent.getAction() == 0) {
            a14Var.x();
            if (!a14Var.y || (v04Var = a14Var.d) == null) {
                a14Var.B(an.D ? 0 : 2);
            } else {
                v04Var.r(false);
                a14Var.y = false;
                a14Var.m(true);
                an.J3(this);
            }
            a14Var.z();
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
            lk4.g(e, true);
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

// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sz3 extends lz3 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ yz3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz3(yz3 yz3Var, Context context, f6c f6cVar, int i) {
        super(context, f6cVar);
        this.k2 = yz3Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // lz3
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // pz3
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
        yz3 yz3Var = this.k2;
        if (yz3Var.a()) {
            zw1.K6(menu, null, yz3Var.O == 3, true, true, true);
        } else {
            yz3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        yz3 yz3Var = this.k2;
        xz3 xz3Var = yz3Var.T;
        if (xz3Var != null) {
            yz3Var.w = z && ((d42) ((sud) xz3Var).b).J;
            if (z) {
                return;
            }
            yz3Var.e();
        }
    }

    @Override // pz3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        yz3 yz3Var = this.k2;
        xq9 xq9Var = yz3Var.c;
        if (xq9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (yz3Var.a() && z2) {
                rpf.b();
                z = true;
            }
            if (yz3Var.n != z) {
                yz3Var.n = z;
                if (z) {
                    this.i2 = xq9Var.d;
                    xq9Var.a(R.drawable.msg_edit, true);
                } else {
                    xq9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tz3 tz3Var;
        yz3 yz3Var = this.k2;
        if (yz3Var.e && motionEvent.getAction() == 0) {
            yz3Var.x();
            if (!yz3Var.y || (tz3Var = yz3Var.d) == null) {
                yz3Var.B(cm.D ? 0 : 2);
            } else {
                tz3Var.r(false);
                yz3Var.y = false;
                yz3Var.m(true);
                cm.H3(this);
            }
            yz3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!cm.H3(this)) {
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
            pj4.g(e, true);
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

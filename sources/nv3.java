// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nv3 extends gv3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ uv3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv3(uv3 uv3Var, Context context, ysb ysbVar, int i) {
        super(context, ysbVar);
        this.h2 = uv3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // gv3
    public final void G(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // kv3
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
        uv3 uv3Var = this.h2;
        if (uv3Var.a()) {
            ov1.D6(menu, null, uv3Var.L == 3, true, true, true);
        } else {
            uv3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        uv3 uv3Var = this.h2;
        tv3 tv3Var = uv3Var.Q;
        if (tv3Var != null) {
            uv3Var.w = z && ((j22) ((red) tv3Var).a).G;
            if (z) {
                return;
            }
            uv3Var.e();
        }
    }

    @Override // kv3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        uv3 uv3Var = this.h2;
        rf9 rf9Var = uv3Var.c;
        if (rf9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (uv3Var.a() && z2) {
                c9f.b();
                z = true;
            }
            if (uv3Var.n != z) {
                uv3Var.n = z;
                if (z) {
                    this.f2 = rf9Var.d;
                    rf9Var.a(R.drawable.msg_edit, true);
                } else {
                    rf9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ov3 ov3Var;
        uv3 uv3Var = this.h2;
        if (uv3Var.e && motionEvent.getAction() == 0) {
            uv3Var.x();
            if (!uv3Var.y || (ov3Var = uv3Var.d) == null) {
                uv3Var.B(gl.D ? 0 : 2);
            } else {
                ov3Var.r(false);
                uv3Var.y = false;
                uv3Var.m(true);
                gl.F3(this);
            }
            uv3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!gl.F3(this)) {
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
            ae4.g(e, true);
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

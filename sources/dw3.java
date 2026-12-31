// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dw3 extends xv3 {
    public Drawable i2;
    public final /* synthetic */ int j2;
    public final /* synthetic */ jw3 k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw3(jw3 jw3Var, Context context, wue wueVar, int i) {
        super(context, wueVar);
        this.k2 = jw3Var;
        this.j2 = i;
        this.i2 = null;
    }

    @Override // xv3
    public final void H(int i, int i2) {
        this.k2.t(i, i2);
    }

    @Override // bw3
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
        jw3 jw3Var = this.k2;
        if (jw3Var.a()) {
            wu1.M6(menu, null, jw3Var.O == 3, true, true, true);
        } else {
            jw3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        jw3 jw3Var = this.k2;
        iw3 iw3Var = jw3Var.T;
        if (iw3Var != null) {
            jw3Var.w = z && ((s12) ((jt2) iw3Var).b).J;
            if (z) {
                return;
            }
            jw3Var.e();
        }
    }

    @Override // bw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        jw3 jw3Var = this.k2;
        mf9 mf9Var = jw3Var.c;
        if (mf9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (jw3Var.a() && z2) {
                efi.b();
                z = true;
            }
            if (jw3Var.n != z) {
                jw3Var.n = z;
                if (z) {
                    this.i2 = mf9Var.d;
                    mf9Var.a(R.drawable.msg_edit, true);
                } else {
                    mf9Var.b(this.i2, true);
                    this.i2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ew3 ew3Var;
        jw3 jw3Var = this.k2;
        if (jw3Var.e && motionEvent.getAction() == 0) {
            jw3Var.x();
            if (!jw3Var.y || (ew3Var = jw3Var.d) == null) {
                jw3Var.B(pm.D ? 0 : 2);
            } else {
                ew3Var.r(false);
                jw3Var.y = false;
                jw3Var.m(true);
                pm.J3(this);
            }
            jw3Var.z();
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
            qe4.g(e, true);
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

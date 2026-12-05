// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class iw3 extends bw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ pw3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw3(pw3 pw3Var, Context context, hvb hvbVar, int i) {
        super(context, hvbVar);
        this.h2 = pw3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // bw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // fw3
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
        pw3 pw3Var = this.h2;
        if (pw3Var.a()) {
            bw1.E6(menu, null, pw3Var.L == 3, true, true, true);
        } else {
            pw3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        pw3 pw3Var = this.h2;
        ow3 ow3Var = pw3Var.Q;
        if (ow3Var != null) {
            pw3Var.w = z && ((w22) ((ghd) ow3Var).a).G;
            if (z) {
                return;
            }
            pw3Var.e();
        }
    }

    @Override // fw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        pw3 pw3Var = this.h2;
        nh9 nh9Var = pw3Var.c;
        if (nh9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (pw3Var.a() && z2) {
                vbf.b();
                z = true;
            }
            if (pw3Var.n != z) {
                pw3Var.n = z;
                if (z) {
                    this.f2 = nh9Var.d;
                    nh9Var.a(R.drawable.msg_edit, true);
                } else {
                    nh9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        jw3 jw3Var;
        pw3 pw3Var = this.h2;
        if (pw3Var.e && motionEvent.getAction() == 0) {
            pw3Var.x();
            if (!pw3Var.y || (jw3Var = pw3Var.d) == null) {
                pw3Var.B(pl.D ? 0 : 2);
            } else {
                jw3Var.r(false);
                pw3Var.y = false;
                pw3Var.m(true);
                pl.G3(this);
            }
            pw3Var.z();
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
            ef4.g(e, true);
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

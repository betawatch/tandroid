// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gw3 extends zv3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ nw3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw3(nw3 nw3Var, Context context, stb stbVar, int i) {
        super(context, stbVar);
        this.h2 = nw3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // zv3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // dw3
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
        nw3 nw3Var = this.h2;
        if (nw3Var.a()) {
            bw1.E6(menu, null, nw3Var.L == 3, true, true, true);
        } else {
            nw3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        nw3 nw3Var = this.h2;
        mw3 mw3Var = nw3Var.Q;
        if (mw3Var != null) {
            nw3Var.w = z && ((w22) ((sfd) mw3Var).a).G;
            if (z) {
                return;
            }
            nw3Var.e();
        }
    }

    @Override // dw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        nw3 nw3Var = this.h2;
        ig9 ig9Var = nw3Var.c;
        if (ig9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (nw3Var.a() && z2) {
                daf.b();
                z = true;
            }
            if (nw3Var.n != z) {
                nw3Var.n = z;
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
        hw3 hw3Var;
        nw3 nw3Var = this.h2;
        if (nw3Var.e && motionEvent.getAction() == 0) {
            nw3Var.x();
            if (!nw3Var.y || (hw3Var = nw3Var.d) == null) {
                nw3Var.B(ol.D ? 0 : 2);
            } else {
                hw3Var.r(false);
                nw3Var.y = false;
                nw3Var.m(true);
                ol.F3(this);
            }
            nw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!ol.F3(this)) {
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

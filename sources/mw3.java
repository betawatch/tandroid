// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mw3 extends fw3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ tw3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw3(tw3 tw3Var, Context context, nvb nvbVar, int i) {
        super(context, nvbVar);
        this.h2 = tw3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // fw3
    public final void H(int i, int i2) {
        this.h2.t(i, i2);
    }

    @Override // jw3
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
        tw3 tw3Var = this.h2;
        if (tw3Var.a()) {
            gw1.E6(menu, null, tw3Var.L == 3, true, true, true);
        } else {
            tw3Var.j(actionMode, menu);
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        tw3 tw3Var = this.h2;
        sw3 sw3Var = tw3Var.Q;
        if (sw3Var != null) {
            tw3Var.w = z && ((b32) ((in6) sw3Var).a).G;
            if (z) {
                return;
            }
            tw3Var.e();
        }
    }

    @Override // jw3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        tw3 tw3Var = this.h2;
        yh9 yh9Var = tw3Var.c;
        if (yh9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (tw3Var.a() && z2) {
                bcf.b();
                z = true;
            }
            if (tw3Var.n != z) {
                tw3Var.n = z;
                if (z) {
                    this.f2 = yh9Var.d;
                    yh9Var.a(R.drawable.msg_edit, true);
                } else {
                    yh9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nw3 nw3Var;
        tw3 tw3Var = this.h2;
        if (tw3Var.e && motionEvent.getAction() == 0) {
            tw3Var.x();
            if (!tw3Var.y || (nw3Var = tw3Var.d) == null) {
                tw3Var.B(ul.D ? 0 : 2);
            } else {
                nw3Var.s(false);
                tw3Var.y = false;
                tw3Var.m(true);
                ul.G3(this);
            }
            tw3Var.z();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!ul.G3(this)) {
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
            if4.g(e, true);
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

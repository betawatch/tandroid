// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mu3 extends hu3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ su3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu3(su3 su3Var, Context context, kqb kqbVar, int i) {
        super(context, kqbVar);
        this.h2 = su3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // hu3
    public final void G(int i, int i2) {
        this.h2.q(i, i2);
    }

    @Override // lu3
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
        su3 su3Var = this.h2;
        if (su3Var.a()) {
            cv1.D6(menu, null, su3Var.M == 3, true, true, true);
        } else {
            su3Var.i(actionMode, menu);
        }
    }

    @Override // lu3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        su3 su3Var = this.h2;
        gd9 gd9Var = su3Var.c;
        if (gd9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (su3Var.a() && z2) {
                e6f.b();
                z = true;
            }
            if (su3Var.n != z) {
                su3Var.n = z;
                if (z) {
                    this.f2 = gd9Var.d;
                    gd9Var.a(R.drawable.msg_edit, true);
                } else {
                    gd9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nu3 nu3Var;
        su3 su3Var = this.h2;
        if (su3Var.e && motionEvent.getAction() == 0) {
            su3Var.u();
            if (!su3Var.y || (nu3Var = su3Var.d) == null) {
                su3Var.x(gl.D ? 0 : 2);
            } else {
                nu3Var.r(false);
                su3Var.y = false;
                su3Var.k(true);
                gl.F3(this);
            }
            su3Var.v();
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
            yc4.g(e, true);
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

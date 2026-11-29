// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class lv3 extends gv3 {
    public Drawable f2;
    public final /* synthetic */ int g2;
    public final /* synthetic */ qv3 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lv3(qv3 qv3Var, Context context, wqb wqbVar, int i) {
        super(context, wqbVar);
        this.h2 = qv3Var;
        this.g2 = i;
        this.f2 = null;
    }

    @Override // gv3
    public final void G(int i, int i2) {
        this.h2.q(i, i2);
    }

    @Override // kv3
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
        qv3 qv3Var = this.h2;
        if (qv3Var.a()) {
            zv1.E6(menu, null, qv3Var.M == 3, true, true, true);
        } else {
            qv3Var.i(actionMode, menu);
        }
    }

    @Override // kv3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        qv3 qv3Var = this.h2;
        qd9 qd9Var = qv3Var.c;
        if (qd9Var != null) {
            boolean z = false;
            boolean z2 = i2 != i;
            if (qv3Var.a() && z2) {
                q6f.b();
                z = true;
            }
            if (qv3Var.n != z) {
                qv3Var.n = z;
                if (z) {
                    this.f2 = qd9Var.d;
                    qd9Var.a(R.drawable.msg_edit, true);
                } else {
                    qd9Var.b(this.f2, true);
                    this.f2 = null;
                }
            }
        }
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mv3 mv3Var;
        qv3 qv3Var = this.h2;
        if (qv3Var.e && motionEvent.getAction() == 0) {
            qv3Var.u();
            if (!qv3Var.y || (mv3Var = qv3Var.d) == null) {
                qv3Var.x(hm.D ? 0 : 2);
            } else {
                mv3Var.r(false);
                qv3Var.y = false;
                qv3Var.k(true);
                hm.E3(this);
            }
            qv3Var.v();
        }
        if (motionEvent.getAction() == 0) {
            boolean isFocused = isFocused();
            requestFocus();
            if (!hm.E3(this)) {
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
            fd4.g(e, true);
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

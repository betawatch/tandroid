// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class nn9 extends u6f {
    public final /* synthetic */ vn9 a;
    public final /* synthetic */ xn9 b;

    public nn9(xn9 xn9Var, vn9 vn9Var) {
        this.b = xn9Var;
        this.a = vn9Var;
    }

    @Override // u6f
    public final void a(boolean z) {
        this.a.d();
        xn9 xn9Var = this.b;
        if (z) {
            ln9 ln9Var = xn9Var.v3;
            xn9Var.x3 = ln9Var.B0;
            xn9Var.y3 = ln9Var.C0;
            xn9Var.z3 = ln9Var.D0;
            xn9Var.setEditTextsLocked(true);
            xn9Var.q3();
            xn9Var.Y2();
            return;
        }
        final int i = xn9Var.x3;
        final int i2 = xn9Var.y3;
        final int i3 = xn9Var.z3;
        xn9Var.x3 = -1;
        xn9Var.y3 = -1;
        xn9Var.z3 = 0;
        boolean z2 = xn9Var.A3;
        final float f = xn9Var.B3;
        final float f2 = xn9Var.C3;
        xn9Var.A3 = false;
        xn9Var.setEditTextsLocked(false);
        xn9Var.Y2();
        if (z2) {
            xn9Var.post(new Runnable() { // from class: mn9
                @Override // java.lang.Runnable
                public final void run() {
                    xn9 xn9Var2 = nn9.this.b;
                    for (int i4 = 0; i4 < xn9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = xn9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof ur9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            ur9 ur9Var = (ur9) childAt;
                            if (xn9.o4(ur9Var.getEditText(), f3, f4)) {
                                return;
                            }
                            if (ur9Var.l() && xn9.o4(ur9Var.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof uk9) {
                            if (xn9.o4(((uk9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof bl9) && xn9.o4(((bl9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        xn9Var2.F4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            xn9Var.post(new zm2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = xn9Var.findFocus();
        if (findFocus instanceof nl9) {
            xn9Var.post(new il9((nl9) findFocus, (byte) 2));
        }
    }
}

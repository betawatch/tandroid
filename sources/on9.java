// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class on9 extends v6f {
    public final /* synthetic */ wn9 a;
    public final /* synthetic */ yn9 b;

    public on9(yn9 yn9Var, wn9 wn9Var) {
        this.b = yn9Var;
        this.a = wn9Var;
    }

    @Override // v6f
    public final void a(boolean z) {
        this.a.d();
        yn9 yn9Var = this.b;
        if (z) {
            mn9 mn9Var = yn9Var.v3;
            yn9Var.x3 = mn9Var.B0;
            yn9Var.y3 = mn9Var.C0;
            yn9Var.z3 = mn9Var.D0;
            yn9Var.setEditTextsLocked(true);
            yn9Var.q3();
            yn9Var.Y2();
            return;
        }
        final int i = yn9Var.x3;
        final int i2 = yn9Var.y3;
        final int i3 = yn9Var.z3;
        yn9Var.x3 = -1;
        yn9Var.y3 = -1;
        yn9Var.z3 = 0;
        boolean z2 = yn9Var.A3;
        final float f = yn9Var.B3;
        final float f2 = yn9Var.C3;
        yn9Var.A3 = false;
        yn9Var.setEditTextsLocked(false);
        yn9Var.Y2();
        if (z2) {
            yn9Var.post(new Runnable() { // from class: nn9
                @Override // java.lang.Runnable
                public final void run() {
                    yn9 yn9Var2 = on9.this.b;
                    for (int i4 = 0; i4 < yn9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = yn9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof ur9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            ur9 ur9Var = (ur9) childAt;
                            if (yn9.o4(ur9Var.getEditText(), f3, f4)) {
                                return;
                            }
                            if (ur9Var.l() && yn9.o4(ur9Var.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof uk9) {
                            if (yn9.o4(((uk9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof bl9) && yn9.o4(((bl9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        yn9Var2.F4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            yn9Var.post(new ym2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = yn9Var.findFocus();
        if (findFocus instanceof nl9) {
            yn9Var.post(new il9((nl9) findFocus, (byte) 2));
        }
    }
}

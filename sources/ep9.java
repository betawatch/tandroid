// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ep9 extends t8f {
    public final /* synthetic */ mp9 a;
    public final /* synthetic */ op9 b;

    public ep9(op9 op9Var, mp9 mp9Var) {
        this.b = op9Var;
        this.a = mp9Var;
    }

    @Override // t8f
    public final void a(boolean z) {
        this.a.e();
        op9 op9Var = this.b;
        if (z) {
            cp9 cp9Var = op9Var.w3;
            op9Var.y3 = cp9Var.B0;
            op9Var.z3 = cp9Var.C0;
            op9Var.A3 = cp9Var.D0;
            op9Var.setEditTextsLocked(true);
            op9Var.q3();
            op9Var.Y2();
            return;
        }
        final int i = op9Var.y3;
        final int i2 = op9Var.z3;
        final int i3 = op9Var.A3;
        op9Var.y3 = -1;
        op9Var.z3 = -1;
        op9Var.A3 = 0;
        boolean z2 = op9Var.B3;
        final float f = op9Var.C3;
        final float f2 = op9Var.D3;
        op9Var.B3 = false;
        op9Var.setEditTextsLocked(false);
        op9Var.Y2();
        if (z2) {
            op9Var.post(new Runnable() { // from class: dp9
                @Override // java.lang.Runnable
                public final void run() {
                    op9 op9Var2 = ep9.this.b;
                    for (int i4 = 0; i4 < op9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = op9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof kt9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            kt9 kt9Var = (kt9) childAt;
                            if (op9.o4(kt9Var.getEditText(), f3, f4)) {
                                return;
                            }
                            if (kt9Var.l() && op9.o4(kt9Var.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof lm9) {
                            if (op9.o4(((lm9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof sm9) && op9.o4(((sm9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        op9Var2.F4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            op9Var.post(new cn2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = op9Var.findFocus();
        if (findFocus instanceof en9) {
            op9Var.post(new zm9((en9) findFocus, (byte) 2));
        }
    }
}

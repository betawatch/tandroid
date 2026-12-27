// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kz9 extends f9h {
    public final /* synthetic */ sz9 a;
    public final /* synthetic */ uz9 b;

    public kz9(uz9 uz9Var, sz9 sz9Var) {
        this.b = uz9Var;
        this.a = sz9Var;
    }

    @Override // f9h
    public final void a(boolean z) {
        this.a.O();
        uz9 uz9Var = this.b;
        if (z) {
            iz9 iz9Var = uz9Var.y3;
            uz9Var.A3 = iz9Var.B0;
            uz9Var.B3 = iz9Var.C0;
            uz9Var.C3 = iz9Var.D0;
            uz9Var.setEditTextsLocked(true);
            uz9Var.s3();
            uz9Var.a3();
            return;
        }
        final int i = uz9Var.A3;
        final int i2 = uz9Var.B3;
        final int i3 = uz9Var.C3;
        uz9Var.A3 = -1;
        uz9Var.B3 = -1;
        uz9Var.C3 = 0;
        boolean z2 = uz9Var.D3;
        final float f = uz9Var.E3;
        final float f2 = uz9Var.F3;
        uz9Var.D3 = false;
        uz9Var.setEditTextsLocked(false);
        uz9Var.a3();
        if (z2) {
            uz9Var.post(new Runnable() { // from class: jz9
                @Override // java.lang.Runnable
                public final void run() {
                    uz9 uz9Var2 = kz9.this.b;
                    for (int i4 = 0; i4 < uz9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = uz9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof p3a;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            p3a p3aVar = (p3a) childAt;
                            if (uz9.q4(p3aVar.getEditText(), f3, f4)) {
                                return;
                            }
                            if (p3aVar.l() && uz9.q4(p3aVar.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof pw9) {
                            if (uz9.q4(((pw9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof ww9) && uz9.q4(((ww9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        uz9Var2.H4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            uz9Var.post(new qp2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = uz9Var.findFocus();
        if (findFocus instanceof ix9) {
            uz9Var.post(new dx9((ix9) findFocus, (byte) 2));
        }
    }
}

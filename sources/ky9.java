// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ky9 extends r7h {
    public final /* synthetic */ sy9 a;
    public final /* synthetic */ uy9 b;

    public ky9(uy9 uy9Var, sy9 sy9Var) {
        this.b = uy9Var;
        this.a = sy9Var;
    }

    @Override // r7h
    public final void a(boolean z) {
        this.a.O();
        uy9 uy9Var = this.b;
        if (z) {
            iy9 iy9Var = uy9Var.y3;
            uy9Var.A3 = iy9Var.B0;
            uy9Var.B3 = iy9Var.C0;
            uy9Var.C3 = iy9Var.D0;
            uy9Var.setEditTextsLocked(true);
            uy9Var.s3();
            uy9Var.a3();
            return;
        }
        final int i = uy9Var.A3;
        final int i2 = uy9Var.B3;
        final int i3 = uy9Var.C3;
        uy9Var.A3 = -1;
        uy9Var.B3 = -1;
        uy9Var.C3 = 0;
        boolean z2 = uy9Var.D3;
        final float f = uy9Var.E3;
        final float f2 = uy9Var.F3;
        uy9Var.D3 = false;
        uy9Var.setEditTextsLocked(false);
        uy9Var.a3();
        if (z2) {
            uy9Var.post(new Runnable() { // from class: jy9
                @Override // java.lang.Runnable
                public final void run() {
                    uy9 uy9Var2 = ky9.this.b;
                    for (int i4 = 0; i4 < uy9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = uy9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof q2a;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            q2a q2aVar = (q2a) childAt;
                            if (uy9.q4(q2aVar.getEditText(), f3, f4)) {
                                return;
                            }
                            if (q2aVar.l() && uy9.q4(q2aVar.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof qv9) {
                            if (uy9.q4(((qv9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof xv9) && uy9.q4(((xv9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        uy9Var2.H4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            uy9Var.post(new pp2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = uy9Var.findFocus();
        if (findFocus instanceof jw9) {
            uy9Var.post(new ew9((jw9) findFocus, (byte) 2));
        }
    }
}

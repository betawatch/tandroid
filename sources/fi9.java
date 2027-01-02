// default package

import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fi9 extends xdi {
    public final /* synthetic */ mi9 a;
    public final /* synthetic */ ni9 b;

    public fi9(ni9 ni9Var, mi9 mi9Var) {
        this.b = ni9Var;
        this.a = mi9Var;
    }

    @Override // xdi
    public final void a(boolean z) {
        this.a.l();
        ni9 ni9Var = this.b;
        if (z) {
            di9 di9Var = ni9Var.y3;
            ni9Var.A3 = di9Var.B0;
            ni9Var.B3 = di9Var.C0;
            ni9Var.C3 = di9Var.D0;
            ni9Var.setEditTextsLocked(true);
            ni9Var.s3();
            ni9Var.a3();
            return;
        }
        final int i = ni9Var.A3;
        final int i2 = ni9Var.B3;
        final int i3 = ni9Var.C3;
        ni9Var.A3 = -1;
        ni9Var.B3 = -1;
        ni9Var.C3 = 0;
        boolean z2 = ni9Var.D3;
        final float f = ni9Var.E3;
        final float f2 = ni9Var.F3;
        ni9Var.D3 = false;
        ni9Var.setEditTextsLocked(false);
        ni9Var.a3();
        if (z2) {
            ni9Var.post(new Runnable() { // from class: ei9
                @Override // java.lang.Runnable
                public final void run() {
                    ni9 ni9Var2 = fi9.this.b;
                    for (int i4 = 0; i4 < ni9Var2.getChildCount(); i4++) {
                        KeyEvent.Callback childAt = ni9Var2.getChildAt(i4);
                        boolean z3 = childAt instanceof wl9;
                        float f3 = f;
                        float f4 = f2;
                        if (z3) {
                            wl9 wl9Var = (wl9) childAt;
                            if (ni9.q4(wl9Var.getEditText(), f3, f4)) {
                                return;
                            }
                            if (wl9Var.l() && ni9.q4(wl9Var.getAuthorEditText(), f3, f4)) {
                                return;
                            }
                        } else if (childAt instanceof tf9) {
                            if (ni9.q4(((tf9) childAt).getCaptionEditText(), f3, f4)) {
                                return;
                            }
                        } else if ((childAt instanceof zf9) && ni9.q4(((zf9) childAt).getEditText(), f3, f4)) {
                            return;
                        }
                    }
                    int i5 = i;
                    if (i5 >= 0) {
                        ni9Var2.H4(i5, i3, i2);
                    }
                }
            });
            return;
        }
        if (i >= 0) {
            ni9Var.post(new tk2(this, i, i3, i2, (byte) 3));
            return;
        }
        View findFocus = ni9Var.findFocus();
        if (findFocus instanceof kg9) {
            ni9Var.post(new gg9((kg9) findFocus, (byte) 2));
        }
    }
}

// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l14 implements flc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ t34 b;

    public l14(t34 t34Var, boolean z) {
        this.b = t34Var;
        this.a = z;
    }

    @Override // flc
    public final void a(int i) {
        t34 t34Var = this.b;
        i14 i14Var = t34Var.h;
        boolean z = false;
        if (i14Var != null) {
            int currentItem = i14Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (t34Var.B1 != i2) {
                t34Var.B1 = i2;
                ye7.e1().edit().putInt("selected_page", i2).commit();
            }
        }
        t34Var.K(i == 0, true);
        if (i == 2 && (this.a || t34Var.w0)) {
            z = true;
        }
        t34Var.P(z, true);
        if (t34Var.u1.z()) {
            if (i == 0) {
                t04 t04Var = t34Var.W;
                if (t04Var != null) {
                    t04Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                y04 y04Var = t34Var.p0;
                if (y04Var != null) {
                    y04Var.d.requestFocus();
                    return;
                }
                return;
            }
            f14 f14Var = t34Var.H0;
            if (f14Var != null) {
                f14Var.d.requestFocus();
            }
        }
    }

    @Override // flc
    public final void b(float f, int i, int i2) {
        t34 t34Var = this.b;
        h34 h34Var = t34Var.H0;
        h34 h34Var2 = t34Var.p0;
        h34 h34Var3 = t34Var.W;
        h14 h14Var = t34Var.D0;
        b14 b14Var = t34Var.E0;
        b24 b24Var = t34Var.q0;
        w04 w04Var = t34Var.i0;
        g24 g24Var = t34Var.Q;
        boolean z = true;
        if (t34Var.y0 != null && t34Var.h0 != null) {
            if (i == 0) {
                g24Var.setVisibility(0);
                w04Var.setVisibility(f == 0.0f ? 8 : 0);
                b24Var.setVisibility(f == 0.0f ? 8 : 0);
                b14Var.setVisibility(8);
                if (h14Var != null) {
                    h14Var.setVisibility(8);
                }
            } else if (i == 1) {
                g24Var.setVisibility(8);
                w04Var.setVisibility(0);
                b24Var.setVisibility(0);
                b14Var.setVisibility(f == 0.0f ? 8 : 0);
                if (h14Var != null) {
                    h14Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                g24Var.setVisibility(8);
                w04Var.setVisibility(8);
                b24Var.setVisibility(8);
                b14Var.setVisibility(0);
                if (h14Var != null) {
                    h14Var.setVisibility(0);
                }
            }
        }
        t34Var.getMeasuredWidth();
        t34Var.getPaddingLeft();
        t34Var.getPaddingRight();
        u24 u24Var = t34Var.u1;
        if (u24Var != null) {
            if (i == 1) {
                u24Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                u24Var.r(3);
            } else {
                u24Var.r(0);
            }
        }
        t34Var.L(true);
        int currentItem = t34Var.h.getCurrentItem();
        h34 h34Var4 = currentItem == 0 ? h34Var3 : currentItem == 1 ? h34Var2 : h34Var;
        String obj = h34Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            h34 h34Var5 = i3 == 0 ? h34Var3 : i3 == 1 ? h34Var2 : h34Var;
            if (h34Var5 != null) {
                f34 f34Var = h34Var5.d;
                if (h34Var5 != h34Var4 && f34Var != null && !f34Var.getText().toString().equals(obj)) {
                    f34Var.setText(obj);
                    f34Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        t34Var.Q(z);
        t34Var.Z();
    }

    @Override // flc
    public final void c(int i) {
    }
}

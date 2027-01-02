// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i04 implements brf {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ d24 b;

    public i04(d24 d24Var, boolean z) {
        this.b = d24Var;
        this.a = z;
    }

    @Override // brf
    public final void a(int i) {
        d24 d24Var = this.b;
        g04 g04Var = d24Var.h;
        boolean z = false;
        if (g04Var != null) {
            int currentItem = g04Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (d24Var.E1 != i2) {
                d24Var.E1 = i2;
                rd7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        d24Var.J(i == 0, true);
        if (i == 2 && (this.a || d24Var.z0)) {
            z = true;
        }
        d24Var.P(z, true);
        if (d24Var.x1.J2()) {
            if (i == 0) {
                yz3 yz3Var = d24Var.c0;
                if (yz3Var != null) {
                    yz3Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                yz3 yz3Var2 = d24Var.s0;
                if (yz3Var2 != null) {
                    yz3Var2.d.requestFocus();
                    return;
                }
                return;
            }
            yz3 yz3Var3 = d24Var.K0;
            if (yz3Var3 != null) {
                yz3Var3.d.requestFocus();
            }
        }
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        d24 d24Var = this.b;
        yz3 yz3Var = d24Var.K0;
        yz3 yz3Var2 = d24Var.s0;
        yz3 yz3Var3 = d24Var.c0;
        ey9 ey9Var = d24Var.G0;
        a04 a04Var = d24Var.H0;
        s04 s04Var = d24Var.t0;
        a04 a04Var2 = d24Var.l0;
        w04 w04Var = d24Var.T;
        boolean z = true;
        if (d24Var.B0 != null && d24Var.k0 != null) {
            if (i == 0) {
                w04Var.setVisibility(0);
                a04Var2.setVisibility(f == 0.0f ? 8 : 0);
                s04Var.setVisibility(f == 0.0f ? 8 : 0);
                a04Var.setVisibility(8);
                if (ey9Var != null) {
                    ey9Var.setVisibility(8);
                }
            } else if (i == 1) {
                w04Var.setVisibility(8);
                a04Var2.setVisibility(0);
                s04Var.setVisibility(0);
                a04Var.setVisibility(f == 0.0f ? 8 : 0);
                if (ey9Var != null) {
                    ey9Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                w04Var.setVisibility(8);
                a04Var2.setVisibility(8);
                s04Var.setVisibility(8);
                a04Var.setVisibility(0);
                if (ey9Var != null) {
                    ey9Var.setVisibility(0);
                }
            }
        }
        d24Var.getMeasuredWidth();
        d24Var.getPaddingLeft();
        d24Var.getPaddingRight();
        i14 i14Var = d24Var.x1;
        if (i14Var != null) {
            if (i == 1) {
                i14Var.H1(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                i14Var.H1(3);
            } else {
                i14Var.H1(0);
            }
        }
        d24Var.L(true);
        int currentItem = d24Var.h.getCurrentItem();
        yz3 yz3Var4 = currentItem == 0 ? yz3Var3 : currentItem == 1 ? yz3Var2 : yz3Var;
        String obj = yz3Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            yz3 yz3Var5 = i3 == 0 ? yz3Var3 : i3 == 1 ? yz3Var2 : yz3Var;
            if (yz3Var5 != null) {
                r14 r14Var = yz3Var5.d;
                if (yz3Var5 != yz3Var4 && r14Var != null && !r14Var.getText().toString().equals(obj)) {
                    r14Var.setText(obj);
                    r14Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        d24Var.Q(z);
        d24Var.Y();
    }

    @Override // brf
    public final void c(int i) {
    }
}

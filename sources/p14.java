// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p14 implements fnc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x34 b;

    public p14(x34 x34Var, boolean z) {
        this.b = x34Var;
        this.a = z;
    }

    @Override // fnc
    public final void a(int i) {
        x34 x34Var = this.b;
        m14 m14Var = x34Var.h;
        boolean z = false;
        if (m14Var != null) {
            int currentItem = m14Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (x34Var.B1 != i2) {
                x34Var.B1 = i2;
                fg7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        x34Var.L(i == 0, true);
        if (i == 2 && (this.a || x34Var.w0)) {
            z = true;
        }
        x34Var.Q(z, true);
        if (x34Var.u1.z()) {
            if (i == 0) {
                x04 x04Var = x34Var.W;
                if (x04Var != null) {
                    x04Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                c14 c14Var = x34Var.p0;
                if (c14Var != null) {
                    c14Var.d.requestFocus();
                    return;
                }
                return;
            }
            j14 j14Var = x34Var.H0;
            if (j14Var != null) {
                j14Var.d.requestFocus();
            }
        }
    }

    @Override // fnc
    public final void b(float f, int i, int i2) {
        x34 x34Var = this.b;
        l34 l34Var = x34Var.H0;
        l34 l34Var2 = x34Var.p0;
        l34 l34Var3 = x34Var.W;
        l14 l14Var = x34Var.D0;
        f14 f14Var = x34Var.E0;
        f24 f24Var = x34Var.q0;
        a14 a14Var = x34Var.i0;
        k24 k24Var = x34Var.Q;
        boolean z = true;
        if (x34Var.y0 != null && x34Var.h0 != null) {
            if (i == 0) {
                k24Var.setVisibility(0);
                a14Var.setVisibility(f == 0.0f ? 8 : 0);
                f24Var.setVisibility(f == 0.0f ? 8 : 0);
                f14Var.setVisibility(8);
                if (l14Var != null) {
                    l14Var.setVisibility(8);
                }
            } else if (i == 1) {
                k24Var.setVisibility(8);
                a14Var.setVisibility(0);
                f24Var.setVisibility(0);
                f14Var.setVisibility(f == 0.0f ? 8 : 0);
                if (l14Var != null) {
                    l14Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                k24Var.setVisibility(8);
                a14Var.setVisibility(8);
                f24Var.setVisibility(8);
                f14Var.setVisibility(0);
                if (l14Var != null) {
                    l14Var.setVisibility(0);
                }
            }
        }
        x34Var.getMeasuredWidth();
        x34Var.getPaddingLeft();
        x34Var.getPaddingRight();
        y24 y24Var = x34Var.u1;
        if (y24Var != null) {
            if (i == 1) {
                y24Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                y24Var.r(3);
            } else {
                y24Var.r(0);
            }
        }
        x34Var.M(true);
        int currentItem = x34Var.h.getCurrentItem();
        l34 l34Var4 = currentItem == 0 ? l34Var3 : currentItem == 1 ? l34Var2 : l34Var;
        String obj = l34Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            l34 l34Var5 = i3 == 0 ? l34Var3 : i3 == 1 ? l34Var2 : l34Var;
            if (l34Var5 != null) {
                j34 j34Var = l34Var5.d;
                if (l34Var5 != l34Var4 && j34Var != null && !j34Var.getText().toString().equals(obj)) {
                    j34Var.setText(obj);
                    j34Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        x34Var.R(z);
        x34Var.Z();
    }

    @Override // fnc
    public final void c(int i) {
    }
}

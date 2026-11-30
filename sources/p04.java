// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class p04 implements ukc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ x24 b;

    public p04(x24 x24Var, boolean z) {
        this.b = x24Var;
        this.a = z;
    }

    @Override // ukc
    public final void a(int i) {
        x24 x24Var = this.b;
        m04 m04Var = x24Var.h;
        boolean z = false;
        if (m04Var != null) {
            int currentItem = m04Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (x24Var.B1 != i2) {
                x24Var.B1 = i2;
                ce7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        x24Var.K(i == 0, true);
        if (i == 2 && (this.a || x24Var.w0)) {
            z = true;
        }
        x24Var.P(z, true);
        if (x24Var.u1.z()) {
            if (i == 0) {
                xz3 xz3Var = x24Var.W;
                if (xz3Var != null) {
                    xz3Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                c04 c04Var = x24Var.p0;
                if (c04Var != null) {
                    c04Var.d.requestFocus();
                    return;
                }
                return;
            }
            j04 j04Var = x24Var.H0;
            if (j04Var != null) {
                j04Var.d.requestFocus();
            }
        }
    }

    @Override // ukc
    public final void b(float f, int i, int i2) {
        x24 x24Var = this.b;
        l24 l24Var = x24Var.H0;
        l24 l24Var2 = x24Var.p0;
        l24 l24Var3 = x24Var.W;
        l04 l04Var = x24Var.D0;
        f04 f04Var = x24Var.E0;
        f14 f14Var = x24Var.q0;
        a04 a04Var = x24Var.i0;
        k14 k14Var = x24Var.Q;
        boolean z = true;
        if (x24Var.y0 != null && x24Var.h0 != null) {
            if (i == 0) {
                k14Var.setVisibility(0);
                a04Var.setVisibility(f == 0.0f ? 8 : 0);
                f14Var.setVisibility(f == 0.0f ? 8 : 0);
                f04Var.setVisibility(8);
                if (l04Var != null) {
                    l04Var.setVisibility(8);
                }
            } else if (i == 1) {
                k14Var.setVisibility(8);
                a04Var.setVisibility(0);
                f14Var.setVisibility(0);
                f04Var.setVisibility(f == 0.0f ? 8 : 0);
                if (l04Var != null) {
                    l04Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                k14Var.setVisibility(8);
                a04Var.setVisibility(8);
                f14Var.setVisibility(8);
                f04Var.setVisibility(0);
                if (l04Var != null) {
                    l04Var.setVisibility(0);
                }
            }
        }
        x24Var.getMeasuredWidth();
        x24Var.getPaddingLeft();
        x24Var.getPaddingRight();
        y14 y14Var = x24Var.u1;
        if (y14Var != null) {
            if (i == 1) {
                y14Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                y14Var.r(3);
            } else {
                y14Var.r(0);
            }
        }
        x24Var.L(true);
        int currentItem = x24Var.h.getCurrentItem();
        l24 l24Var4 = currentItem == 0 ? l24Var3 : currentItem == 1 ? l24Var2 : l24Var;
        String obj = l24Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            l24 l24Var5 = i3 == 0 ? l24Var3 : i3 == 1 ? l24Var2 : l24Var;
            if (l24Var5 != null) {
                j24 j24Var = l24Var5.d;
                if (l24Var5 != l24Var4 && j24Var != null && !j24Var.getText().toString().equals(obj)) {
                    j24Var.setText(obj);
                    j24Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        x24Var.Q(z);
        x24Var.Y();
    }

    @Override // ukc
    public final void c(int i) {
    }
}

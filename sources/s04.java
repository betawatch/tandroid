// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s04 implements cmc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ a34 b;

    public s04(a34 a34Var, boolean z) {
        this.b = a34Var;
        this.a = z;
    }

    @Override // cmc
    public final void a(int i) {
        a34 a34Var = this.b;
        p04 p04Var = a34Var.h;
        boolean z = false;
        if (p04Var != null) {
            int currentItem = p04Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (a34Var.B1 != i2) {
                a34Var.B1 = i2;
                ef7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        a34Var.K(i == 0, true);
        if (i == 2 && (this.a || a34Var.w0)) {
            z = true;
        }
        a34Var.P(z, true);
        if (a34Var.u1.z()) {
            if (i == 0) {
                a04 a04Var = a34Var.W;
                if (a04Var != null) {
                    a04Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                f04 f04Var = a34Var.p0;
                if (f04Var != null) {
                    f04Var.d.requestFocus();
                    return;
                }
                return;
            }
            m04 m04Var = a34Var.H0;
            if (m04Var != null) {
                m04Var.d.requestFocus();
            }
        }
    }

    @Override // cmc
    public final void b(float f, int i, int i2) {
        a34 a34Var = this.b;
        o24 o24Var = a34Var.H0;
        o24 o24Var2 = a34Var.p0;
        o24 o24Var3 = a34Var.W;
        o04 o04Var = a34Var.D0;
        i04 i04Var = a34Var.E0;
        i14 i14Var = a34Var.q0;
        d04 d04Var = a34Var.i0;
        n14 n14Var = a34Var.Q;
        boolean z = true;
        if (a34Var.y0 != null && a34Var.h0 != null) {
            if (i == 0) {
                n14Var.setVisibility(0);
                d04Var.setVisibility(f == 0.0f ? 8 : 0);
                i14Var.setVisibility(f == 0.0f ? 8 : 0);
                i04Var.setVisibility(8);
                if (o04Var != null) {
                    o04Var.setVisibility(8);
                }
            } else if (i == 1) {
                n14Var.setVisibility(8);
                d04Var.setVisibility(0);
                i14Var.setVisibility(0);
                i04Var.setVisibility(f == 0.0f ? 8 : 0);
                if (o04Var != null) {
                    o04Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                n14Var.setVisibility(8);
                d04Var.setVisibility(8);
                i14Var.setVisibility(8);
                i04Var.setVisibility(0);
                if (o04Var != null) {
                    o04Var.setVisibility(0);
                }
            }
        }
        a34Var.getMeasuredWidth();
        a34Var.getPaddingLeft();
        a34Var.getPaddingRight();
        b24 b24Var = a34Var.u1;
        if (b24Var != null) {
            if (i == 1) {
                b24Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                b24Var.r(3);
            } else {
                b24Var.r(0);
            }
        }
        a34Var.L(true);
        int currentItem = a34Var.h.getCurrentItem();
        o24 o24Var4 = currentItem == 0 ? o24Var3 : currentItem == 1 ? o24Var2 : o24Var;
        String obj = o24Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            o24 o24Var5 = i3 == 0 ? o24Var3 : i3 == 1 ? o24Var2 : o24Var;
            if (o24Var5 != null) {
                m24 m24Var = o24Var5.d;
                if (o24Var5 != o24Var4 && m24Var != null && !m24Var.getText().toString().equals(obj)) {
                    m24Var.setText(obj);
                    m24Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        a34Var.Q(z);
        a34Var.Z();
    }

    @Override // cmc
    public final void c(int i) {
    }
}

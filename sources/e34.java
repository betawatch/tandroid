// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e34 implements dsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ m54 b;

    public e34(m54 m54Var, boolean z) {
        this.b = m54Var;
        this.a = z;
    }

    @Override // dsc
    public final void a(int i) {
        m54 m54Var = this.b;
        b34 b34Var = m54Var.h;
        boolean z = false;
        if (b34Var != null) {
            int currentItem = b34Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (m54Var.B1 != i2) {
                m54Var.B1 = i2;
                ij7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        m54Var.L(i == 0, true);
        if (i == 2 && (this.a || m54Var.w0)) {
            z = true;
        }
        m54Var.Q(z, true);
        if (m54Var.u1.z()) {
            if (i == 0) {
                m24 m24Var = m54Var.W;
                if (m24Var != null) {
                    m24Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                r24 r24Var = m54Var.p0;
                if (r24Var != null) {
                    r24Var.d.requestFocus();
                    return;
                }
                return;
            }
            y24 y24Var = m54Var.H0;
            if (y24Var != null) {
                y24Var.d.requestFocus();
            }
        }
    }

    @Override // dsc
    public final void b(float f, int i, int i2) {
        m54 m54Var = this.b;
        a54 a54Var = m54Var.H0;
        a54 a54Var2 = m54Var.p0;
        a54 a54Var3 = m54Var.W;
        a34 a34Var = m54Var.D0;
        u24 u24Var = m54Var.E0;
        u34 u34Var = m54Var.q0;
        p24 p24Var = m54Var.i0;
        z34 z34Var = m54Var.Q;
        boolean z = true;
        if (m54Var.y0 != null && m54Var.h0 != null) {
            if (i == 0) {
                z34Var.setVisibility(0);
                p24Var.setVisibility(f == 0.0f ? 8 : 0);
                u34Var.setVisibility(f == 0.0f ? 8 : 0);
                u24Var.setVisibility(8);
                if (a34Var != null) {
                    a34Var.setVisibility(8);
                }
            } else if (i == 1) {
                z34Var.setVisibility(8);
                p24Var.setVisibility(0);
                u34Var.setVisibility(0);
                u24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (a34Var != null) {
                    a34Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                z34Var.setVisibility(8);
                p24Var.setVisibility(8);
                u34Var.setVisibility(8);
                u24Var.setVisibility(0);
                if (a34Var != null) {
                    a34Var.setVisibility(0);
                }
            }
        }
        m54Var.getMeasuredWidth();
        m54Var.getPaddingLeft();
        m54Var.getPaddingRight();
        n44 n44Var = m54Var.u1;
        if (n44Var != null) {
            if (i == 1) {
                n44Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                n44Var.r(3);
            } else {
                n44Var.r(0);
            }
        }
        m54Var.M(true);
        int currentItem = m54Var.h.getCurrentItem();
        a54 a54Var4 = currentItem == 0 ? a54Var3 : currentItem == 1 ? a54Var2 : a54Var;
        String obj = a54Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            a54 a54Var5 = i3 == 0 ? a54Var3 : i3 == 1 ? a54Var2 : a54Var;
            if (a54Var5 != null) {
                y44 y44Var = a54Var5.d;
                if (a54Var5 != a54Var4 && y44Var != null && !y44Var.getText().toString().equals(obj)) {
                    y44Var.setText(obj);
                    y44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        m54Var.R(z);
        m54Var.Z();
    }

    @Override // dsc
    public final void c(int i) {
    }
}

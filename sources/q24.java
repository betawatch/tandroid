// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class q24 implements kqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ y44 b;

    public q24(y44 y44Var, boolean z) {
        this.b = y44Var;
        this.a = z;
    }

    @Override // kqc
    public final void a(int i) {
        y44 y44Var = this.b;
        n24 n24Var = y44Var.h;
        boolean z = false;
        if (n24Var != null) {
            int currentItem = n24Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (y44Var.B1 != i2) {
                y44Var.B1 = i2;
                li7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        y44Var.L(i == 0, true);
        if (i == 2 && (this.a || y44Var.w0)) {
            z = true;
        }
        y44Var.Q(z, true);
        if (y44Var.u1.z()) {
            if (i == 0) {
                z14 z14Var = y44Var.W;
                if (z14Var != null) {
                    z14Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                e24 e24Var = y44Var.p0;
                if (e24Var != null) {
                    e24Var.d.requestFocus();
                    return;
                }
                return;
            }
            k24 k24Var = y44Var.H0;
            if (k24Var != null) {
                k24Var.d.requestFocus();
            }
        }
    }

    @Override // kqc
    public final void b(float f, int i, int i2) {
        y44 y44Var = this.b;
        m44 m44Var = y44Var.H0;
        m44 m44Var2 = y44Var.p0;
        m44 m44Var3 = y44Var.W;
        m24 m24Var = y44Var.D0;
        h24 h24Var = y44Var.E0;
        g34 g34Var = y44Var.q0;
        c24 c24Var = y44Var.i0;
        l34 l34Var = y44Var.Q;
        boolean z = true;
        if (y44Var.y0 != null && y44Var.h0 != null) {
            if (i == 0) {
                l34Var.setVisibility(0);
                c24Var.setVisibility(f == 0.0f ? 8 : 0);
                g34Var.setVisibility(f == 0.0f ? 8 : 0);
                h24Var.setVisibility(8);
                if (m24Var != null) {
                    m24Var.setVisibility(8);
                }
            } else if (i == 1) {
                l34Var.setVisibility(8);
                c24Var.setVisibility(0);
                g34Var.setVisibility(0);
                h24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (m24Var != null) {
                    m24Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                l34Var.setVisibility(8);
                c24Var.setVisibility(8);
                g34Var.setVisibility(8);
                h24Var.setVisibility(0);
                if (m24Var != null) {
                    m24Var.setVisibility(0);
                }
            }
        }
        y44Var.getMeasuredWidth();
        y44Var.getPaddingLeft();
        y44Var.getPaddingRight();
        z34 z34Var = y44Var.u1;
        if (z34Var != null) {
            if (i == 1) {
                z34Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                z34Var.r(3);
            } else {
                z34Var.r(0);
            }
        }
        y44Var.M(true);
        int currentItem = y44Var.h.getCurrentItem();
        m44 m44Var4 = currentItem == 0 ? m44Var3 : currentItem == 1 ? m44Var2 : m44Var;
        String obj = m44Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            m44 m44Var5 = i3 == 0 ? m44Var3 : i3 == 1 ? m44Var2 : m44Var;
            if (m44Var5 != null) {
                k44 k44Var = m44Var5.d;
                if (m44Var5 != m44Var4 && k44Var != null && !k44Var.getText().toString().equals(obj)) {
                    k44Var.setText(obj);
                    k44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        y44Var.R(z);
        y44Var.Z();
    }

    @Override // kqc
    public final void c(int i) {
    }
}

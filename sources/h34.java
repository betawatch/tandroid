// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h34 implements psc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p54 b;

    public h34(p54 p54Var, boolean z) {
        this.b = p54Var;
        this.a = z;
    }

    @Override // psc
    public final void a(int i) {
        p54 p54Var = this.b;
        e34 e34Var = p54Var.h;
        boolean z = false;
        if (e34Var != null) {
            int currentItem = e34Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (p54Var.B1 != i2) {
                p54Var.B1 = i2;
                oj7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        p54Var.L(i == 0, true);
        if (i == 2 && (this.a || p54Var.w0)) {
            z = true;
        }
        p54Var.Q(z, true);
        if (p54Var.u1.z()) {
            if (i == 0) {
                p24 p24Var = p54Var.W;
                if (p24Var != null) {
                    p24Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                u24 u24Var = p54Var.p0;
                if (u24Var != null) {
                    u24Var.d.requestFocus();
                    return;
                }
                return;
            }
            b34 b34Var = p54Var.H0;
            if (b34Var != null) {
                b34Var.d.requestFocus();
            }
        }
    }

    @Override // psc
    public final void b(float f, int i, int i2) {
        p54 p54Var = this.b;
        d54 d54Var = p54Var.H0;
        d54 d54Var2 = p54Var.p0;
        d54 d54Var3 = p54Var.W;
        d34 d34Var = p54Var.D0;
        x24 x24Var = p54Var.E0;
        x34 x34Var = p54Var.q0;
        s24 s24Var = p54Var.i0;
        c44 c44Var = p54Var.Q;
        boolean z = true;
        if (p54Var.y0 != null && p54Var.h0 != null) {
            if (i == 0) {
                c44Var.setVisibility(0);
                s24Var.setVisibility(f == 0.0f ? 8 : 0);
                x34Var.setVisibility(f == 0.0f ? 8 : 0);
                x24Var.setVisibility(8);
                if (d34Var != null) {
                    d34Var.setVisibility(8);
                }
            } else if (i == 1) {
                c44Var.setVisibility(8);
                s24Var.setVisibility(0);
                x34Var.setVisibility(0);
                x24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (d34Var != null) {
                    d34Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                c44Var.setVisibility(8);
                s24Var.setVisibility(8);
                x34Var.setVisibility(8);
                x24Var.setVisibility(0);
                if (d34Var != null) {
                    d34Var.setVisibility(0);
                }
            }
        }
        p54Var.getMeasuredWidth();
        p54Var.getPaddingLeft();
        p54Var.getPaddingRight();
        q44 q44Var = p54Var.u1;
        if (q44Var != null) {
            if (i == 1) {
                q44Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                q44Var.r(3);
            } else {
                q44Var.r(0);
            }
        }
        p54Var.M(true);
        int currentItem = p54Var.h.getCurrentItem();
        d54 d54Var4 = currentItem == 0 ? d54Var3 : currentItem == 1 ? d54Var2 : d54Var;
        String obj = d54Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            d54 d54Var5 = i3 == 0 ? d54Var3 : i3 == 1 ? d54Var2 : d54Var;
            if (d54Var5 != null) {
                b54 b54Var = d54Var5.d;
                if (d54Var5 != d54Var4 && b54Var != null && !b54Var.getText().toString().equals(obj)) {
                    b54Var.setText(obj);
                    b54Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        p54Var.R(z);
        p54Var.Z();
    }

    @Override // psc
    public final void c(int i) {
    }
}

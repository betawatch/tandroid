// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class g34 implements wvc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ n54 b;

    public g34(n54 n54Var, boolean z) {
        this.b = n54Var;
        this.a = z;
    }

    @Override // wvc
    public final void a(int i) {
        n54 n54Var = this.b;
        d34 d34Var = n54Var.h;
        boolean z = false;
        if (d34Var != null) {
            int currentItem = d34Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (n54Var.B1 != i2) {
                n54Var.B1 = i2;
                pk7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        n54Var.K(i == 0, true);
        if (i == 2 && (this.a || n54Var.w0)) {
            z = true;
        }
        n54Var.P(z, true);
        if (n54Var.u1.z()) {
            if (i == 0) {
                o24 o24Var = n54Var.W;
                if (o24Var != null) {
                    o24Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                t24 t24Var = n54Var.p0;
                if (t24Var != null) {
                    t24Var.d.requestFocus();
                    return;
                }
                return;
            }
            a34 a34Var = n54Var.H0;
            if (a34Var != null) {
                a34Var.d.requestFocus();
            }
        }
    }

    @Override // wvc
    public final void b(float f, int i, int i2) {
        n54 n54Var = this.b;
        b54 b54Var = n54Var.H0;
        b54 b54Var2 = n54Var.p0;
        b54 b54Var3 = n54Var.W;
        c34 c34Var = n54Var.D0;
        w24 w24Var = n54Var.E0;
        w34 w34Var = n54Var.q0;
        r24 r24Var = n54Var.i0;
        a44 a44Var = n54Var.Q;
        boolean z = true;
        if (n54Var.y0 != null && n54Var.h0 != null) {
            if (i == 0) {
                a44Var.setVisibility(0);
                r24Var.setVisibility(f == 0.0f ? 8 : 0);
                w34Var.setVisibility(f == 0.0f ? 8 : 0);
                w24Var.setVisibility(8);
                if (c34Var != null) {
                    c34Var.setVisibility(8);
                }
            } else if (i == 1) {
                a44Var.setVisibility(8);
                r24Var.setVisibility(0);
                w34Var.setVisibility(0);
                w24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (c34Var != null) {
                    c34Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                a44Var.setVisibility(8);
                r24Var.setVisibility(8);
                w34Var.setVisibility(8);
                w24Var.setVisibility(0);
                if (c34Var != null) {
                    c34Var.setVisibility(0);
                }
            }
        }
        n54Var.getMeasuredWidth();
        n54Var.getPaddingLeft();
        n54Var.getPaddingRight();
        o44 o44Var = n54Var.u1;
        if (o44Var != null) {
            if (i == 1) {
                o44Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                o44Var.r(3);
            } else {
                o44Var.r(0);
            }
        }
        n54Var.L(true);
        int currentItem = n54Var.h.getCurrentItem();
        b54 b54Var4 = currentItem == 0 ? b54Var3 : currentItem == 1 ? b54Var2 : b54Var;
        String obj = b54Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            b54 b54Var5 = i3 == 0 ? b54Var3 : i3 == 1 ? b54Var2 : b54Var;
            if (b54Var5 != null) {
                z44 z44Var = b54Var5.d;
                if (b54Var5 != b54Var4 && z44Var != null && !z44Var.getText().toString().equals(obj)) {
                    z44Var.setText(obj);
                    z44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        n54Var.Q(z);
        n54Var.Y();
    }

    @Override // wvc
    public final void c(int i) {
    }
}

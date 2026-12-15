// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class g34 implements lsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ o54 b;

    public g34(o54 o54Var, boolean z) {
        this.b = o54Var;
        this.a = z;
    }

    @Override // lsc
    public final void a(int i) {
        o54 o54Var = this.b;
        d34 d34Var = o54Var.h;
        boolean z = false;
        if (d34Var != null) {
            int currentItem = d34Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (o54Var.B1 != i2) {
                o54Var.B1 = i2;
                lj7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        o54Var.L(i == 0, true);
        if (i == 2 && (this.a || o54Var.w0)) {
            z = true;
        }
        o54Var.Q(z, true);
        if (o54Var.u1.z()) {
            if (i == 0) {
                o24 o24Var = o54Var.W;
                if (o24Var != null) {
                    o24Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                t24 t24Var = o54Var.p0;
                if (t24Var != null) {
                    t24Var.d.requestFocus();
                    return;
                }
                return;
            }
            a34 a34Var = o54Var.H0;
            if (a34Var != null) {
                a34Var.d.requestFocus();
            }
        }
    }

    @Override // lsc
    public final void b(float f, int i, int i2) {
        o54 o54Var = this.b;
        c54 c54Var = o54Var.H0;
        c54 c54Var2 = o54Var.p0;
        c54 c54Var3 = o54Var.W;
        c34 c34Var = o54Var.D0;
        w24 w24Var = o54Var.E0;
        w34 w34Var = o54Var.q0;
        r24 r24Var = o54Var.i0;
        b44 b44Var = o54Var.Q;
        boolean z = true;
        if (o54Var.y0 != null && o54Var.h0 != null) {
            if (i == 0) {
                b44Var.setVisibility(0);
                r24Var.setVisibility(f == 0.0f ? 8 : 0);
                w34Var.setVisibility(f == 0.0f ? 8 : 0);
                w24Var.setVisibility(8);
                if (c34Var != null) {
                    c34Var.setVisibility(8);
                }
            } else if (i == 1) {
                b44Var.setVisibility(8);
                r24Var.setVisibility(0);
                w34Var.setVisibility(0);
                w24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (c34Var != null) {
                    c34Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                b44Var.setVisibility(8);
                r24Var.setVisibility(8);
                w34Var.setVisibility(8);
                w24Var.setVisibility(0);
                if (c34Var != null) {
                    c34Var.setVisibility(0);
                }
            }
        }
        o54Var.getMeasuredWidth();
        o54Var.getPaddingLeft();
        o54Var.getPaddingRight();
        p44 p44Var = o54Var.u1;
        if (p44Var != null) {
            if (i == 1) {
                p44Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                p44Var.r(3);
            } else {
                p44Var.r(0);
            }
        }
        o54Var.M(true);
        int currentItem = o54Var.h.getCurrentItem();
        c54 c54Var4 = currentItem == 0 ? c54Var3 : currentItem == 1 ? c54Var2 : c54Var;
        String obj = c54Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            c54 c54Var5 = i3 == 0 ? c54Var3 : i3 == 1 ? c54Var2 : c54Var;
            if (c54Var5 != null) {
                a54 a54Var = c54Var5.d;
                if (c54Var5 != c54Var4 && a54Var != null && !a54Var.getText().toString().equals(obj)) {
                    a54Var.setText(obj);
                    a54Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        o54Var.R(z);
        o54Var.Z();
    }

    @Override // lsc
    public final void c(int i) {
    }
}

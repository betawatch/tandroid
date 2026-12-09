// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s24 implements uqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ a54 b;

    public s24(a54 a54Var, boolean z) {
        this.b = a54Var;
        this.a = z;
    }

    @Override // uqc
    public final void a(int i) {
        a54 a54Var = this.b;
        p24 p24Var = a54Var.h;
        boolean z = false;
        if (p24Var != null) {
            int currentItem = p24Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (a54Var.B1 != i2) {
                a54Var.B1 = i2;
                xi7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        a54Var.L(i == 0, true);
        if (i == 2 && (this.a || a54Var.w0)) {
            z = true;
        }
        a54Var.Q(z, true);
        if (a54Var.u1.z()) {
            if (i == 0) {
                b24 b24Var = a54Var.W;
                if (b24Var != null) {
                    b24Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                g24 g24Var = a54Var.p0;
                if (g24Var != null) {
                    g24Var.d.requestFocus();
                    return;
                }
                return;
            }
            m24 m24Var = a54Var.H0;
            if (m24Var != null) {
                m24Var.d.requestFocus();
            }
        }
    }

    @Override // uqc
    public final void b(float f, int i, int i2) {
        a54 a54Var = this.b;
        o44 o44Var = a54Var.H0;
        o44 o44Var2 = a54Var.p0;
        o44 o44Var3 = a54Var.W;
        o24 o24Var = a54Var.D0;
        j24 j24Var = a54Var.E0;
        i34 i34Var = a54Var.q0;
        e24 e24Var = a54Var.i0;
        n34 n34Var = a54Var.Q;
        boolean z = true;
        if (a54Var.y0 != null && a54Var.h0 != null) {
            if (i == 0) {
                n34Var.setVisibility(0);
                e24Var.setVisibility(f == 0.0f ? 8 : 0);
                i34Var.setVisibility(f == 0.0f ? 8 : 0);
                j24Var.setVisibility(8);
                if (o24Var != null) {
                    o24Var.setVisibility(8);
                }
            } else if (i == 1) {
                n34Var.setVisibility(8);
                e24Var.setVisibility(0);
                i34Var.setVisibility(0);
                j24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (o24Var != null) {
                    o24Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                n34Var.setVisibility(8);
                e24Var.setVisibility(8);
                i34Var.setVisibility(8);
                j24Var.setVisibility(0);
                if (o24Var != null) {
                    o24Var.setVisibility(0);
                }
            }
        }
        a54Var.getMeasuredWidth();
        a54Var.getPaddingLeft();
        a54Var.getPaddingRight();
        b44 b44Var = a54Var.u1;
        if (b44Var != null) {
            if (i == 1) {
                b44Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                b44Var.r(3);
            } else {
                b44Var.r(0);
            }
        }
        a54Var.M(true);
        int currentItem = a54Var.h.getCurrentItem();
        o44 o44Var4 = currentItem == 0 ? o44Var3 : currentItem == 1 ? o44Var2 : o44Var;
        String obj = o44Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            o44 o44Var5 = i3 == 0 ? o44Var3 : i3 == 1 ? o44Var2 : o44Var;
            if (o44Var5 != null) {
                m44 m44Var = o44Var5.d;
                if (o44Var5 != o44Var4 && m44Var != null && !m44Var.getText().toString().equals(obj)) {
                    m44Var.setText(obj);
                    m44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        a54Var.R(z);
        a54Var.Z();
    }

    @Override // uqc
    public final void c(int i) {
    }
}

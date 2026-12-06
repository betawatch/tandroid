// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o24 implements aqc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ w44 b;

    public o24(w44 w44Var, boolean z) {
        this.b = w44Var;
        this.a = z;
    }

    @Override // aqc
    public final void a(int i) {
        w44 w44Var = this.b;
        l24 l24Var = w44Var.h;
        boolean z = false;
        if (l24Var != null) {
            int currentItem = l24Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (w44Var.B1 != i2) {
                w44Var.B1 = i2;
                qh7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        w44Var.L(i == 0, true);
        if (i == 2 && (this.a || w44Var.w0)) {
            z = true;
        }
        w44Var.Q(z, true);
        if (w44Var.u1.z()) {
            if (i == 0) {
                w14 w14Var = w44Var.W;
                if (w14Var != null) {
                    w14Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                b24 b24Var = w44Var.p0;
                if (b24Var != null) {
                    b24Var.d.requestFocus();
                    return;
                }
                return;
            }
            i24 i24Var = w44Var.H0;
            if (i24Var != null) {
                i24Var.d.requestFocus();
            }
        }
    }

    @Override // aqc
    public final void b(float f, int i, int i2) {
        w44 w44Var = this.b;
        k44 k44Var = w44Var.H0;
        k44 k44Var2 = w44Var.p0;
        k44 k44Var3 = w44Var.W;
        k24 k24Var = w44Var.D0;
        e24 e24Var = w44Var.E0;
        e34 e34Var = w44Var.q0;
        z14 z14Var = w44Var.i0;
        j34 j34Var = w44Var.Q;
        boolean z = true;
        if (w44Var.y0 != null && w44Var.h0 != null) {
            if (i == 0) {
                j34Var.setVisibility(0);
                z14Var.setVisibility(f == 0.0f ? 8 : 0);
                e34Var.setVisibility(f == 0.0f ? 8 : 0);
                e24Var.setVisibility(8);
                if (k24Var != null) {
                    k24Var.setVisibility(8);
                }
            } else if (i == 1) {
                j34Var.setVisibility(8);
                z14Var.setVisibility(0);
                e34Var.setVisibility(0);
                e24Var.setVisibility(f == 0.0f ? 8 : 0);
                if (k24Var != null) {
                    k24Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                j34Var.setVisibility(8);
                z14Var.setVisibility(8);
                e34Var.setVisibility(8);
                e24Var.setVisibility(0);
                if (k24Var != null) {
                    k24Var.setVisibility(0);
                }
            }
        }
        w44Var.getMeasuredWidth();
        w44Var.getPaddingLeft();
        w44Var.getPaddingRight();
        x34 x34Var = w44Var.u1;
        if (x34Var != null) {
            if (i == 1) {
                x34Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                x34Var.r(3);
            } else {
                x34Var.r(0);
            }
        }
        w44Var.M(true);
        int currentItem = w44Var.h.getCurrentItem();
        k44 k44Var4 = currentItem == 0 ? k44Var3 : currentItem == 1 ? k44Var2 : k44Var;
        String obj = k44Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            k44 k44Var5 = i3 == 0 ? k44Var3 : i3 == 1 ? k44Var2 : k44Var;
            if (k44Var5 != null) {
                i44 i44Var = k44Var5.d;
                if (k44Var5 != k44Var4 && i44Var != null && !i44Var.getText().toString().equals(obj)) {
                    i44Var.setText(obj);
                    i44Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        w44Var.R(z);
        w44Var.Z();
    }

    @Override // aqc
    public final void c(int i) {
    }
}

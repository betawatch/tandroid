// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class b64 implements x2d {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i84 b;

    public b64(i84 i84Var, boolean z) {
        this.b = i84Var;
        this.a = z;
    }

    @Override // x2d
    public final void a(int i) {
        i84 i84Var = this.b;
        y54 y54Var = i84Var.h;
        boolean z = false;
        if (y54Var != null) {
            int currentItem = y54Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (i84Var.E1 != i2) {
                i84Var.E1 = i2;
                ep7.d1().edit().putInt("selected_page", i2).commit();
            }
        }
        i84Var.J(i == 0, true);
        if (i == 2 && (this.a || i84Var.z0)) {
            z = true;
        }
        i84Var.P(z, true);
        if (i84Var.x1.z()) {
            if (i == 0) {
                k54 k54Var = i84Var.c0;
                if (k54Var != null) {
                    k54Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                p54 p54Var = i84Var.s0;
                if (p54Var != null) {
                    p54Var.d.requestFocus();
                    return;
                }
                return;
            }
            v54 v54Var = i84Var.K0;
            if (v54Var != null) {
                v54Var.d.requestFocus();
            }
        }
    }

    @Override // x2d
    public final void b(float f, int i, int i2) {
        i84 i84Var = this.b;
        w74 w74Var = i84Var.K0;
        w74 w74Var2 = i84Var.s0;
        w74 w74Var3 = i84Var.c0;
        x54 x54Var = i84Var.G0;
        s54 s54Var = i84Var.H0;
        r64 r64Var = i84Var.t0;
        n54 n54Var = i84Var.l0;
        v64 v64Var = i84Var.T;
        boolean z = true;
        if (i84Var.B0 != null && i84Var.k0 != null) {
            if (i == 0) {
                v64Var.setVisibility(0);
                n54Var.setVisibility(f == 0.0f ? 8 : 0);
                r64Var.setVisibility(f == 0.0f ? 8 : 0);
                s54Var.setVisibility(8);
                if (x54Var != null) {
                    x54Var.setVisibility(8);
                }
            } else if (i == 1) {
                v64Var.setVisibility(8);
                n54Var.setVisibility(0);
                r64Var.setVisibility(0);
                s54Var.setVisibility(f == 0.0f ? 8 : 0);
                if (x54Var != null) {
                    x54Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                v64Var.setVisibility(8);
                n54Var.setVisibility(8);
                r64Var.setVisibility(8);
                s54Var.setVisibility(0);
                if (x54Var != null) {
                    x54Var.setVisibility(0);
                }
            }
        }
        i84Var.getMeasuredWidth();
        i84Var.getPaddingLeft();
        i84Var.getPaddingRight();
        j74 j74Var = i84Var.x1;
        if (j74Var != null) {
            if (i == 1) {
                j74Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                j74Var.r(3);
            } else {
                j74Var.r(0);
            }
        }
        i84Var.K(true);
        int currentItem = i84Var.h.getCurrentItem();
        w74 w74Var4 = currentItem == 0 ? w74Var3 : currentItem == 1 ? w74Var2 : w74Var;
        String obj = w74Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            w74 w74Var5 = i3 == 0 ? w74Var3 : i3 == 1 ? w74Var2 : w74Var;
            if (w74Var5 != null) {
                u74 u74Var = w74Var5.d;
                if (w74Var5 != w74Var4 && u74Var != null && !u74Var.getText().toString().equals(obj)) {
                    u74Var.setText(obj);
                    u74Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        i84Var.Q(z);
        i84Var.Y();
    }

    @Override // x2d
    public final void c(int i) {
    }
}

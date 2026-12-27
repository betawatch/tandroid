// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b74 implements yme {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ i94 b;

    public b74(i94 i94Var, boolean z) {
        this.b = i94Var;
        this.a = z;
    }

    @Override // yme
    public final void a(int i) {
        i94 i94Var = this.b;
        y64 y64Var = i94Var.h;
        boolean z = false;
        if (y64Var != null) {
            int currentItem = y64Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (i94Var.E1 != i2) {
                i94Var.E1 = i2;
                wp7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        i94Var.J(i == 0, true);
        if (i == 2 && (this.a || i94Var.z0)) {
            z = true;
        }
        i94Var.O(z, true);
        if (i94Var.x1.z()) {
            if (i == 0) {
                k64 k64Var = i94Var.c0;
                if (k64Var != null) {
                    k64Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                p64 p64Var = i94Var.s0;
                if (p64Var != null) {
                    p64Var.d.requestFocus();
                    return;
                }
                return;
            }
            v64 v64Var = i94Var.K0;
            if (v64Var != null) {
                v64Var.d.requestFocus();
            }
        }
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        i94 i94Var = this.b;
        w84 w84Var = i94Var.K0;
        w84 w84Var2 = i94Var.s0;
        w84 w84Var3 = i94Var.c0;
        x64 x64Var = i94Var.G0;
        s64 s64Var = i94Var.H0;
        r74 r74Var = i94Var.t0;
        n64 n64Var = i94Var.l0;
        v74 v74Var = i94Var.T;
        boolean z = true;
        if (i94Var.B0 != null && i94Var.k0 != null) {
            if (i == 0) {
                v74Var.setVisibility(0);
                n64Var.setVisibility(f == 0.0f ? 8 : 0);
                r74Var.setVisibility(f == 0.0f ? 8 : 0);
                s64Var.setVisibility(8);
                if (x64Var != null) {
                    x64Var.setVisibility(8);
                }
            } else if (i == 1) {
                v74Var.setVisibility(8);
                n64Var.setVisibility(0);
                r74Var.setVisibility(0);
                s64Var.setVisibility(f == 0.0f ? 8 : 0);
                if (x64Var != null) {
                    x64Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                v74Var.setVisibility(8);
                n64Var.setVisibility(8);
                r74Var.setVisibility(8);
                s64Var.setVisibility(0);
                if (x64Var != null) {
                    x64Var.setVisibility(0);
                }
            }
        }
        i94Var.getMeasuredWidth();
        i94Var.getPaddingLeft();
        i94Var.getPaddingRight();
        j84 j84Var = i94Var.x1;
        if (j84Var != null) {
            if (i == 1) {
                j84Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                j84Var.r(3);
            } else {
                j84Var.r(0);
            }
        }
        i94Var.K(true);
        int currentItem = i94Var.h.getCurrentItem();
        w84 w84Var4 = currentItem == 0 ? w84Var3 : currentItem == 1 ? w84Var2 : w84Var;
        String obj = w84Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            w84 w84Var5 = i3 == 0 ? w84Var3 : i3 == 1 ? w84Var2 : w84Var;
            if (w84Var5 != null) {
                u84 u84Var = w84Var5.d;
                if (w84Var5 != w84Var4 && u84Var != null && !u84Var.getText().toString().equals(obj)) {
                    u84Var.setText(obj);
                    u84Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        i94Var.Q(z);
        i94Var.Y();
    }

    @Override // yme
    public final void c(int i) {
    }
}

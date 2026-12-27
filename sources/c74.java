// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c74 implements noe {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ j94 b;

    public c74(j94 j94Var, boolean z) {
        this.b = j94Var;
        this.a = z;
    }

    @Override // noe
    public final void a(int i) {
        j94 j94Var = this.b;
        z64 z64Var = j94Var.h;
        boolean z = false;
        if (z64Var != null) {
            int currentItem = z64Var.getCurrentItem();
            int i2 = currentItem == 2 ? 1 : currentItem == 1 ? 2 : 0;
            if (j94Var.E1 != i2) {
                j94Var.E1 = i2;
                kq7.f1().edit().putInt("selected_page", i2).commit();
            }
        }
        j94Var.J(i == 0, true);
        if (i == 2 && (this.a || j94Var.z0)) {
            z = true;
        }
        j94Var.O(z, true);
        if (j94Var.x1.z()) {
            if (i == 0) {
                l64 l64Var = j94Var.c0;
                if (l64Var != null) {
                    l64Var.d.requestFocus();
                    return;
                }
                return;
            }
            if (i == 1) {
                q64 q64Var = j94Var.s0;
                if (q64Var != null) {
                    q64Var.d.requestFocus();
                    return;
                }
                return;
            }
            w64 w64Var = j94Var.K0;
            if (w64Var != null) {
                w64Var.d.requestFocus();
            }
        }
    }

    @Override // noe
    public final void b(float f, int i, int i2) {
        j94 j94Var = this.b;
        x84 x84Var = j94Var.K0;
        x84 x84Var2 = j94Var.s0;
        x84 x84Var3 = j94Var.c0;
        y64 y64Var = j94Var.G0;
        t64 t64Var = j94Var.H0;
        s74 s74Var = j94Var.t0;
        o64 o64Var = j94Var.l0;
        w74 w74Var = j94Var.T;
        boolean z = true;
        if (j94Var.B0 != null && j94Var.k0 != null) {
            if (i == 0) {
                w74Var.setVisibility(0);
                o64Var.setVisibility(f == 0.0f ? 8 : 0);
                s74Var.setVisibility(f == 0.0f ? 8 : 0);
                t64Var.setVisibility(8);
                if (y64Var != null) {
                    y64Var.setVisibility(8);
                }
            } else if (i == 1) {
                w74Var.setVisibility(8);
                o64Var.setVisibility(0);
                s74Var.setVisibility(0);
                t64Var.setVisibility(f == 0.0f ? 8 : 0);
                if (y64Var != null) {
                    y64Var.setVisibility(f != 0.0f ? 0 : 8);
                }
            } else if (i == 2) {
                w74Var.setVisibility(8);
                o64Var.setVisibility(8);
                s74Var.setVisibility(8);
                t64Var.setVisibility(0);
                if (y64Var != null) {
                    y64Var.setVisibility(0);
                }
            }
        }
        j94Var.getMeasuredWidth();
        j94Var.getPaddingLeft();
        j94Var.getPaddingRight();
        k84 k84Var = j94Var.x1;
        if (k84Var != null) {
            if (i == 1) {
                k84Var.r(i2 == 0 ? 0 : 2);
            } else if (i == 2) {
                k84Var.r(3);
            } else {
                k84Var.r(0);
            }
        }
        j94Var.K(true);
        int currentItem = j94Var.h.getCurrentItem();
        x84 x84Var4 = currentItem == 0 ? x84Var3 : currentItem == 1 ? x84Var2 : x84Var;
        String obj = x84Var4.d.getText().toString();
        int i3 = 0;
        while (i3 < 3) {
            x84 x84Var5 = i3 == 0 ? x84Var3 : i3 == 1 ? x84Var2 : x84Var;
            if (x84Var5 != null) {
                v84 v84Var = x84Var5.d;
                if (x84Var5 != x84Var4 && v84Var != null && !v84Var.getText().toString().equals(obj)) {
                    v84Var.setText(obj);
                    v84Var.setSelection(obj.length());
                }
            }
            i3++;
        }
        if ((i != 0 || f <= 0.0f) && i != 1) {
            z = false;
        }
        j94Var.Q(z);
        j94Var.Y();
    }

    @Override // noe
    public final void c(int i) {
    }
}

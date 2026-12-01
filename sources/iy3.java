// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public class iy3 extends yx0 implements kr7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final fx3 j1;
    public final gx3 k1;
    public final vr1 l1;
    public final hy3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ew4 s1;
    public float t1;
    public rhc u1;
    public l41 v1;
    public whc w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy3(atb atbVar, Context context, boolean z, boolean z2) {
        super(1, atbVar, context, true);
        byte b = 1;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new fx3();
        this.k1 = new gx3();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        H(etb.v0(etb.h5, atbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new ix3(this, context);
        vr1 vr1Var = new vr1((byte) 2, context, this);
        this.l1 = vr1Var;
        vr1Var.b = z ? 0 : y1;
        vr1Var.setAdapter(new hx3(this, z, context));
        this.b.addView(vr1Var, vxe.e(-1, -1, 87));
        new s06(this.b, false, new ex3(this, b2));
        if (!z) {
            hy3 hy3Var = new hy3(context);
            this.m1 = hy3Var;
            hy3Var.H = new ex3(this, b);
            hy3Var.G = vr1Var.b;
            hy3Var.invalidate();
            this.b.addView(hy3Var, vxe.e(-1, -2, 87));
        }
        or7.f(this.a).b(this, or7.x0);
        or7.f(this.a).b(this, or7.B0);
        boolean z3 = zd4.j;
        if (!z) {
            nv6.d0(this.a).D(5);
            nv6.d0(this.a).y();
            nv6.d0(this.a).Y0(true, true, false, 0);
        }
        nv6.d0(this.a).D(0);
        nv6.d0(this.a).Y0(false, true, false, 0);
        nv6.d0(this.a).Y0(false, true, false, 2);
        nv6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // yx0
    public final boolean A() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        by3 by3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(gb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof xx3) {
                by3 by3Var2 = ((xx3) view).f;
                if (by3Var2 != null) {
                    gl.u1(by3Var2.e);
                }
            } else if ((view instanceof rx3) && (by3Var = ((rx3) view).d) != null) {
                gl.u1(by3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new lm3((Object) this, i, (byte) 3))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void D0() {
        ArrayList arrayList = this.x1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gy3 gy3Var = (gy3) obj;
            boolean z0 = gy3Var.f.z0(6);
            ArrayList arrayList2 = gy3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((cy3) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (z0 != (i2 >= 0)) {
                if (z0) {
                    arrayList2.add(size2, new dy3(gy3Var, 6, R.drawable.filled_widget_captions, ue6.M0(2131744087, null)));
                } else {
                    arrayList2.remove(i2);
                }
                gy3Var.requestLayout();
                gy3Var.invalidate();
            }
        }
    }

    public final void E0(whc whcVar) {
        this.w1 = whcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof xx3) {
                wx3 wx3Var = ((xx3) view).c;
                if (wx3Var.I == null) {
                    wx3Var.D(null);
                }
            }
        }
    }

    @Override // yx0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? gl.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.x0;
        int i4 = or7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof xx3) {
                    xx3 xx3Var = (xx3) view;
                    if (i == i4 || ((xx3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (xx3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        wx3 wx3Var = xx3Var.c;
                        if (wx3Var.I == null) {
                            wx3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        or7.f(this.a).n(this, or7.x0);
        or7.f(this.a).n(this, or7.B0);
        B0();
        super.dismiss();
        boolean z = zd4.j;
    }

    @Override // yx0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (v0 = etb.v0(etb.h5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.r1 = v0;
            t0(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}

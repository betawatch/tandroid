// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public class b44 extends h01 implements r28 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final y24 m1;
    public final z24 n1;
    public final eu1 o1;
    public final a44 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public m35 v1;
    public float w1;
    public ywc x1;
    public x61 y1;
    public dxc z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b44(z6c z6cVar, Context context, boolean z, boolean z2) {
        super(1, z6cVar, context, true);
        byte b = 1;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new y24();
        this.n1 = new z24();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        F(d7c.u0(d7c.b5, z6cVar));
        this.u1 = this.I0;
        this.w = true;
        byte b2 = 0;
        w0(false);
        this.b = new b34(this, context);
        eu1 eu1Var = new eu1((byte) 2, context, this);
        this.o1 = eu1Var;
        eu1Var.b = z ? 0 : B1;
        eu1Var.setAdapter(new a34(this, z, context));
        this.b.addView(eu1Var, eff.e(-1, -1, 87));
        new pa6(this.b, false, new x24(this, b2));
        if (!z) {
            a44 a44Var = new a44(context);
            this.p1 = a44Var;
            a44Var.K = new x24(this, b);
            a44Var.J = eu1Var.b;
            a44Var.invalidate();
            this.b.addView(a44Var, eff.e(-1, -2, 87));
        }
        v28.f(this.a).b(this, v28.z0);
        v28.f(this.a).b(this, v28.D0);
        boolean z3 = rk4.j;
        if (!z) {
            i57.e0(this.a).E(5);
            i57.e0(this.a).z();
            i57.e0(this.a).Z0(true, true, false, 0);
        }
        i57.e0(this.a).E(0);
        i57.e0(this.a).Z0(false, true, false, 0);
        i57.e0(this.a).Z0(false, true, false, 2);
        i57.e0(this.a).Z0(false, true, false, 7);
    }

    @Override // h01
    public final boolean A() {
        return this.o1.getTranslationY() >= ((float) ((int) this.q1));
    }

    public boolean A0(Integer num) {
        return num.intValue() != 6;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        u34 u34Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof q34) {
                u34 u34Var2 = ((q34) view).f;
                if (u34Var2 != null) {
                    cn.x1(u34Var2.e);
                }
            } else if ((view instanceof k34) && (u34Var = ((k34) view).d) != null) {
                cn.x1(u34Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new l53((Object) this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void E0() {
        ArrayList arrayList = this.A1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z34 z34Var = (z34) obj;
            boolean A0 = z34Var.f.A0(6);
            ArrayList arrayList2 = z34Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((v34) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (A0 != (i2 >= 0)) {
                if (A0) {
                    arrayList2.add(size2, new w34(z34Var, 6, R.drawable.filled_widget_captions, uo6.M0(2131743893, null)));
                } else {
                    arrayList2.remove(i2);
                }
                z34Var.requestLayout();
                z34Var.invalidate();
            }
        }
    }

    public final void F0(dxc dxcVar) {
        this.z1 = dxcVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof q34) {
                p34 p34Var = ((q34) view).c;
                if (p34Var.L == null) {
                    p34Var.D(null);
                }
            }
        }
    }

    @Override // h01
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? cn.q.y : (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.z0;
        int i4 = v28.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof q34) {
                    q34 q34Var = (q34) view;
                    if (i == i4 || ((q34Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (q34Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        p34 p34Var = q34Var.c;
                        if (p34Var.L == null) {
                            p34Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        v28.f(this.a).n(this, v28.z0);
        v28.f(this.a).n(this, v28.D0);
        C0();
        super.dismiss();
        boolean z = rk4.j;
    }

    @Override // h01
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.H0 >= 0 || this.I0 != this.u1 || (u0 = d7c.u0(d7c.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.u1 = u0;
            t0(u0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public boolean z0(Integer num) {
        return true;
    }
}

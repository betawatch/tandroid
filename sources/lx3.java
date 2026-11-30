// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class lx3 extends nx0 implements hq7 {
    public static int C1 = 1;
    public ogc A1;
    public final ArrayList B1;
    public String l1;
    public int m1;
    public final hw3 n1;
    public final iw3 o1;
    public final kr1 p1;
    public final kx3 q1;
    public float r1;
    public final boolean s1;
    public final boolean t1;
    public boolean u1;
    public int v1;
    public iv4 w1;
    public float x1;
    public jgc y1;
    public a41 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lx3(trb trbVar, Context context, boolean z, boolean z2) {
        super(1, trbVar, context, true);
        byte b = 1;
        this.l1 = null;
        this.m1 = -1;
        this.n1 = new hw3();
        this.o1 = new iw3();
        this.r1 = -1.0f;
        this.B1 = new ArrayList();
        this.s1 = z;
        this.t1 = z2;
        this.G = true;
        K(xrb.v0(xrb.h5, trbVar));
        this.v1 = this.H0;
        this.x = true;
        byte b2 = 0;
        A0(false);
        this.b = new kw3(this, context);
        kr1 kr1Var = new kr1((byte) 2, context, this);
        this.p1 = kr1Var;
        kr1Var.b = z ? 0 : C1;
        kr1Var.setAdapter(new jw3(this, z, context));
        this.b.addView(kr1Var, rwe.e(-1, -1, 87));
        new vz5(this.b, false, new gw3(this, b2));
        if (!z) {
            kx3 kx3Var = new kx3(context);
            this.q1 = kx3Var;
            kx3Var.H = new gw3(this, b);
            kx3Var.G = kr1Var.b;
            kx3Var.invalidate();
            this.b.addView(kx3Var, rwe.e(-1, -2, 87));
        }
        lq7.f(this.a).b(this, lq7.x0);
        lq7.f(this.a).b(this, lq7.B0);
        boolean z3 = ed4.j;
        if (!z) {
            qu6.d0(this.a).D(5);
            qu6.d0(this.a).y();
            qu6.d0(this.a).Y0(true, true, false, 0);
        }
        qu6.d0(this.a).D(0);
        qu6.d0(this.a).Y0(false, true, false, 0);
        qu6.d0(this.a).Y0(false, true, false, 2);
        qu6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // nx0
    public final boolean D() {
        return this.p1.getTranslationY() >= ((float) ((int) this.r1));
    }

    public boolean E0(Integer num) {
        return true;
    }

    public boolean F0(Integer num) {
        return num.intValue() != 6;
    }

    public boolean G0(Runnable runnable) {
        return true;
    }

    public final void H0() {
        ex3 ex3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
        for (View view : this.p1.getViewPages()) {
            if (view instanceof ax3) {
                ex3 ex3Var2 = ((ax3) view).f;
                if (ex3Var2 != null) {
                    hl.u1(ex3Var2.e);
                }
            } else if ((view instanceof tw3) && (ex3Var = ((tw3) view).d) != null) {
                hl.u1(ex3Var.e);
            }
        }
    }

    public final void I0(int i) {
        if (E0(Integer.valueOf(i))) {
            if ((i != 1 || G0(new tl3((Object) this, i, (byte) 3))) && ((Boolean) this.A1.a(Integer.valueOf(i))).booleanValue()) {
                dismiss();
            }
        }
    }

    public final void J0() {
        ArrayList arrayList = this.B1;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jx3 jx3Var = (jx3) obj;
            boolean F0 = jx3Var.f.F0(6);
            ArrayList arrayList2 = jx3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((fx3) arrayList2.get(i3)).a;
                if (b == 6) {
                    i2 = i3;
                }
                if (size2 == arrayList2.size() && (b == 1 || b == 2 || b == 3)) {
                    size2 = i3;
                }
                i3++;
            }
            if (F0 != (i2 >= 0)) {
                if (F0) {
                    arrayList2.add(size2, new gx3(jx3Var, 6, R.drawable.filled_widget_captions, xd6.M0(2131744089, null)));
                } else {
                    arrayList2.remove(i2);
                }
                jx3Var.requestLayout();
                jx3Var.invalidate();
            }
        }
    }

    public final void K0(ogc ogcVar) {
        this.A1 = ogcVar;
        for (View view : this.p1.getViewPages()) {
            if (view instanceof ax3) {
                zw3 zw3Var = ((ax3) view).c;
                if (zw3Var.I == null) {
                    zw3Var.D(null);
                }
            }
        }
    }

    @Override // nx0
    public final int P() {
        return this.b.getMeasuredHeight() <= 0 ? hl.q.y : (int) (this.b.getMeasuredHeight() - this.p1.getY());
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.x0;
        int i4 = lq7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.p1.getViewPages()) {
                if (view instanceof ax3) {
                    ax3 ax3Var = (ax3) view;
                    if (i == i4 || ((ax3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (ax3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        zw3 zw3Var = ax3Var.c;
                        if (zw3Var.I == null) {
                            zw3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        lq7.f(this.a).n(this, lq7.x0);
        lq7.f(this.a).n(this, lq7.B0);
        H0();
        super.dismiss();
        boolean z = ed4.j;
    }

    @Override // nx0
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 >= 0 || this.H0 != this.v1 || (v0 = xrb.v0(xrb.h5, this.J0)) == this.H0) {
                return;
            }
            this.H0 = v0;
            this.v1 = v0;
            y0(v0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}

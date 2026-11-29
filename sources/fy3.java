// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public class fy3 extends my0 implements kp7 {
    public static int C1 = 1;
    public sfc A1;
    public final ArrayList B1;
    public String l1;
    public int m1;
    public final bx3 n1;
    public final cx3 o1;
    public final is1 p1;
    public final ey3 q1;
    public float r1;
    public final boolean s1;
    public final boolean t1;
    public boolean u1;
    public int v1;
    public iv4 w1;
    public float x1;
    public nfc y1;
    public z41 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy3(wqb wqbVar, Context context, boolean z, boolean z2) {
        super(1, wqbVar, context, true);
        byte b = 1;
        this.l1 = null;
        this.m1 = -1;
        this.n1 = new bx3();
        this.o1 = new cx3();
        this.r1 = -1.0f;
        this.B1 = new ArrayList();
        this.s1 = z;
        this.t1 = z2;
        this.G = true;
        K(brb.v0(brb.h5, wqbVar));
        this.v1 = this.H0;
        this.x = true;
        byte b2 = 0;
        A0(false);
        this.b = new ex3(this, context);
        is1 is1Var = new is1((byte) 2, context, this);
        this.p1 = is1Var;
        is1Var.b = z ? 0 : C1;
        is1Var.setAdapter(new dx3(this, z, context));
        this.b.addView(is1Var, dve.e(-1, -1, 87));
        new nz5(this.b, false, new ax3(this, b2));
        if (!z) {
            ey3 ey3Var = new ey3(context);
            this.q1 = ey3Var;
            ey3Var.H = new ax3(this, b);
            ey3Var.G = is1Var.b;
            ey3Var.invalidate();
            this.b.addView(ey3Var, dve.e(-1, -2, 87));
        }
        op7.f(this.a).b(this, op7.x0);
        op7.f(this.a).b(this, op7.B0);
        boolean z3 = fd4.j;
        if (!z) {
            iu6.d0(this.a).D(5);
            iu6.d0(this.a).y();
            iu6.d0(this.a).Y0(true, true, false, 0);
        }
        iu6.d0(this.a).D(0);
        iu6.d0(this.a).Y0(false, true, false, 0);
        iu6.d0(this.a).Y0(false, true, false, 2);
        iu6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // my0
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
        yx3 yx3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
        for (View view : this.p1.getViewPages()) {
            if (view instanceof ux3) {
                yx3 yx3Var2 = ((ux3) view).f;
                if (yx3Var2 != null) {
                    hm.t1(yx3Var2.e);
                }
            } else if ((view instanceof ox3) && (yx3Var = ((ox3) view).d) != null) {
                hm.t1(yx3Var.e);
            }
        }
    }

    public final void I0(int i) {
        if (E0(Integer.valueOf(i))) {
            if ((i != 1 || G0(new om3((Object) this, i, (byte) 3))) && ((Boolean) this.A1.a(Integer.valueOf(i))).booleanValue()) {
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
            dy3 dy3Var = (dy3) obj;
            boolean F0 = dy3Var.f.F0(6);
            ArrayList arrayList2 = dy3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((zx3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new ay3(dy3Var, 6, R.drawable.filled_widget_captions, nd6.M0(2131744065, null)));
                } else {
                    arrayList2.remove(i2);
                }
                dy3Var.requestLayout();
                dy3Var.invalidate();
            }
        }
    }

    public final void K0(sfc sfcVar) {
        this.A1 = sfcVar;
        for (View view : this.p1.getViewPages()) {
            if (view instanceof ux3) {
                tx3 tx3Var = ((ux3) view).c;
                if (tx3Var.I == null) {
                    tx3Var.D(null);
                }
            }
        }
    }

    @Override // my0
    public final int P() {
        return this.b.getMeasuredHeight() <= 0 ? hm.q.y : (int) (this.b.getMeasuredHeight() - this.p1.getY());
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.x0;
        int i4 = op7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.p1.getViewPages()) {
                if (view instanceof ux3) {
                    ux3 ux3Var = (ux3) view;
                    if (i == i4 || ((ux3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (ux3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        tx3 tx3Var = ux3Var.c;
                        if (tx3Var.I == null) {
                            tx3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        op7.f(this.a).n(this, op7.x0);
        op7.f(this.a).n(this, op7.B0);
        H0();
        super.dismiss();
        boolean z = fd4.j;
    }

    @Override // my0
    public final void q0() {
        int v0;
        super.q0();
        try {
            if (this.G0 >= 0 || this.H0 != this.v1 || (v0 = brb.v0(brb.h5, this.J0)) == this.H0) {
                return;
            }
            this.H0 = v0;
            this.v1 = v0;
            y0(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}

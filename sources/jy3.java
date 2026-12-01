// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class jy3 extends yx0 implements jr7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final fx3 j1;
    public final gx3 k1;
    public final vr1 l1;
    public final iy3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public fw4 s1;
    public float t1;
    public ohc u1;
    public l41 v1;
    public thc w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy3(ysb ysbVar, Context context, boolean z, boolean z2) {
        super(1, ysbVar, context, true);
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
        H(ctb.v0(ctb.h5, ysbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new ix3(this, context);
        vr1 vr1Var = new vr1((byte) 2, context, this);
        this.l1 = vr1Var;
        vr1Var.b = z ? 0 : y1;
        vr1Var.setAdapter(new hx3(this, z, context));
        this.b.addView(vr1Var, uxe.e(-1, -1, 87));
        new t06(this.b, false, new ex3(this, b2));
        if (!z) {
            iy3 iy3Var = new iy3(context);
            this.m1 = iy3Var;
            iy3Var.H = new ex3(this, b);
            iy3Var.G = vr1Var.b;
            iy3Var.invalidate();
            this.b.addView(iy3Var, uxe.e(-1, -2, 87));
        }
        nr7.f(this.a).b(this, nr7.x0);
        nr7.f(this.a).b(this, nr7.B0);
        boolean z3 = ae4.j;
        if (!z) {
            ov6.d0(this.a).D(5);
            ov6.d0(this.a).y();
            ov6.d0(this.a).Y0(true, true, false, 0);
        }
        ov6.d0(this.a).D(0);
        ov6.d0(this.a).Y0(false, true, false, 0);
        ov6.d0(this.a).Y0(false, true, false, 2);
        ov6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // yx0
    public final boolean A() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        cy3 cy3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(gb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof yx3) {
                cy3 cy3Var2 = ((yx3) view).f;
                if (cy3Var2 != null) {
                    gl.u1(cy3Var2.e);
                }
            } else if ((view instanceof sx3) && (cy3Var = ((sx3) view).d) != null) {
                gl.u1(cy3Var.e);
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
            hy3 hy3Var = (hy3) obj;
            boolean z0 = hy3Var.f.z0(6);
            ArrayList arrayList2 = hy3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((dy3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new ey3(hy3Var, 6, R.drawable.filled_widget_captions, ve6.M0(2131744089, null)));
                } else {
                    arrayList2.remove(i2);
                }
                hy3Var.requestLayout();
                hy3Var.invalidate();
            }
        }
    }

    public final void E0(thc thcVar) {
        this.w1 = thcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof yx3) {
                xx3 xx3Var = ((yx3) view).c;
                if (xx3Var.I == null) {
                    xx3Var.D(null);
                }
            }
        }
    }

    @Override // yx0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? gl.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.x0;
        int i4 = nr7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof yx3) {
                    yx3 yx3Var = (yx3) view;
                    if (i == i4 || ((yx3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (yx3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        xx3 xx3Var = yx3Var.c;
                        if (xx3Var.I == null) {
                            xx3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        nr7.f(this.a).n(this, nr7.x0);
        nr7.f(this.a).n(this, nr7.B0);
        B0();
        super.dismiss();
        boolean z = ae4.j;
    }

    @Override // yx0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (v0 = ctb.v0(ctb.h5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.r1 = v0;
            t0(v0);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}

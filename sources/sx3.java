// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class sx3 extends ny0 implements fq7 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final rw3 m1;
    public final rw3 n1;
    public final lr1 o1;
    public final rx3 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public zu4 v1;
    public float w1;
    public tjf x1;
    public z41 y1;
    public yjf z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx3(ave aveVar, Context context, boolean z, boolean z2) {
        super(1, aveVar, context, true);
        byte b = 1;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new rw3();
        this.n1 = new rw3();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        E(eve.u0(eve.b5, aveVar));
        this.u1 = this.I0;
        this.w = true;
        byte b2 = 0;
        w0(false);
        this.b = new tw3(this, context);
        lr1 lr1Var = new lr1((byte) 2, context, this);
        this.o1 = lr1Var;
        lr1Var.b = z ? 0 : B1;
        lr1Var.setAdapter(new sw3(this, z, context));
        this.b.addView(lr1Var, f2i.e(-1, -1, 87));
        new bz5(this.b, false, new qw3(this, b2));
        if (!z) {
            rx3 rx3Var = new rx3(context);
            this.p1 = rx3Var;
            rx3Var.K = new qw3(this, b);
            rx3Var.J = lr1Var.b;
            rx3Var.invalidate();
            this.b.addView(rx3Var, f2i.e(-1, -2, 87));
        }
        jq7.f(this.a).b(this, jq7.z0);
        jq7.f(this.a).b(this, jq7.D0);
        boolean z3 = xc4.j;
        if (!z) {
            ut6.e0(this.a).E(5);
            ut6.e0(this.a).z();
            ut6.e0(this.a).Z0(true, true, false, 0);
        }
        ut6.e0(this.a).E(0);
        ut6.e0(this.a).Z0(false, true, false, 0);
        ut6.e0(this.a).Z0(false, true, false, 2);
        ut6.e0(this.a).Z0(false, true, false, 7);
    }

    public boolean A0(Integer num) {
        return num.intValue() != 6;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        lx3 lx3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof hx3) {
                lx3 lx3Var2 = ((hx3) view).f;
                if (lx3Var2 != null) {
                    pm.x1(lx3Var2.e);
                }
            } else if ((view instanceof bx3) && (lx3Var = ((bx3) view).d) != null) {
                pm.x1(lx3Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new wz2((Object) this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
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
            qx3 qx3Var = (qx3) obj;
            boolean A0 = qx3Var.f.A0(6);
            ArrayList arrayList2 = qx3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((mx3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new nx3(qx3Var, 6, R.drawable.filled_widget_captions, md6.M0(2131743795, null)));
                } else {
                    arrayList2.remove(i2);
                }
                qx3Var.requestLayout();
                qx3Var.invalidate();
            }
        }
    }

    public final void F0(yjf yjfVar) {
        this.z1 = yjfVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof hx3) {
                gx3 gx3Var = ((hx3) view).c;
                if (gx3Var.L == null) {
                    gx3Var.D(null);
                }
            }
        }
    }

    @Override // ny0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? pm.q.y : (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.z0;
        int i4 = jq7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof hx3) {
                    hx3 hx3Var = (hx3) view;
                    if (i == i4 || ((hx3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (hx3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        gx3 gx3Var = hx3Var.c;
                        if (gx3Var.L == null) {
                            gx3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        jq7.f(this.a).n(this, jq7.z0);
        jq7.f(this.a).n(this, jq7.D0);
        C0();
        super.dismiss();
        boolean z = xc4.j;
    }

    @Override // ny0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.u1 || (u0 = eve.u0(eve.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.u1 = u0;
            u0(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0
    public final boolean z() {
        return this.o1.getTranslationY() >= ((float) ((int) this.q1));
    }

    public boolean z0(Integer num) {
        return true;
    }
}

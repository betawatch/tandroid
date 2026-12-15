// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public class a04 extends vy0 implements nv7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final xy3 j1;
    public final yy3 k1;
    public final rs1 l1;
    public final zz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public gy4 s1;
    public float t1;
    public tmc u1;
    public i51 v1;
    public ymc w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a04(yxb yxbVar, Context context, boolean z, boolean z2) {
        super(1, yxbVar, context, true);
        byte b = 1;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new xy3();
        this.k1 = new yy3();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        H(cyb.u0(cyb.b5, yxbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new az3(this, context);
        rs1 rs1Var = new rs1((byte) 2, context, this);
        this.l1 = rs1Var;
        rs1Var.b = z ? 0 : y1;
        rs1Var.setAdapter(new zy3(this, z, context));
        this.b.addView(rs1Var, h3f.e(-1, -1, 87));
        new d46(this.b, false, new wy3(this, b2));
        if (!z) {
            zz3 zz3Var = new zz3(context);
            this.m1 = zz3Var;
            zz3Var.H = new wy3(this, b);
            zz3Var.G = rs1Var.b;
            zz3Var.invalidate();
            this.b.addView(zz3Var, h3f.e(-1, -2, 87));
        }
        rv7.f(this.a).b(this, rv7.z0);
        rv7.f(this.a).b(this, rv7.D0);
        boolean z3 = bg4.j;
        if (!z) {
            py6.d0(this.a).D(5);
            py6.d0(this.a).y();
            py6.d0(this.a).Y0(true, true, false, 0);
        }
        py6.d0(this.a).D(0);
        py6.d0(this.a).Y0(false, true, false, 0);
        py6.d0(this.a).Y0(false, true, false, 2);
        py6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // vy0
    public final boolean A() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        tz3 tz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(kb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof pz3) {
                tz3 tz3Var2 = ((pz3) view).f;
                if (tz3Var2 != null) {
                    bm.w1(tz3Var2.e);
                }
            } else if ((view instanceof jz3) && (tz3Var = ((jz3) view).d) != null) {
                bm.w1(tz3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new f33((Object) this, i, (byte) 5))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            yz3 yz3Var = (yz3) obj;
            boolean z0 = yz3Var.f.z0(6);
            ArrayList arrayList2 = yz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((uz3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new vz3(yz3Var, 6, R.drawable.filled_widget_captions, hi6.M0(2131744000, null)));
                } else {
                    arrayList2.remove(i2);
                }
                yz3Var.requestLayout();
                yz3Var.invalidate();
            }
        }
    }

    public final void E0(ymc ymcVar) {
        this.w1 = ymcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof pz3) {
                oz3 oz3Var = ((pz3) view).c;
                if (oz3Var.I == null) {
                    oz3Var.D(null);
                }
            }
        }
    }

    @Override // vy0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? bm.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.z0;
        int i4 = rv7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof pz3) {
                    pz3 pz3Var = (pz3) view;
                    if (i == i4 || ((pz3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (pz3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        oz3 oz3Var = pz3Var.c;
                        if (oz3Var.I == null) {
                            oz3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        rv7.f(this.a).n(this, rv7.z0);
        rv7.f(this.a).n(this, rv7.D0);
        B0();
        super.dismiss();
        boolean z = bg4.j;
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (u0 = cyb.u0(cyb.b5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = u0;
            this.r1 = u0;
            t0(u0);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}

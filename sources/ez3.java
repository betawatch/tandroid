// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ez3 extends ly0 implements nt7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final by3 j1;
    public final cy3 k1;
    public final is1 l1;
    public final dz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ix4 s1;
    public float t1;
    public bkc u1;
    public y41 v1;
    public gkc w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez3(hvb hvbVar, Context context, boolean z, boolean z2) {
        super(1, hvbVar, context, true);
        byte b = 1;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new by3();
        this.k1 = new cy3();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        G(lvb.v0(lvb.h5, hvbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new ey3(this, context);
        is1 is1Var = new is1((byte) 2, context, this);
        this.l1 = is1Var;
        is1Var.b = z ? 0 : y1;
        is1Var.setAdapter(new dy3(this, z, context));
        this.b.addView(is1Var, j0f.e(-1, -1, 87));
        new x16(this.b, false, new ay3(this, b2));
        if (!z) {
            dz3 dz3Var = new dz3(context);
            this.m1 = dz3Var;
            dz3Var.H = new ay3(this, b);
            dz3Var.G = is1Var.b;
            dz3Var.invalidate();
            this.b.addView(dz3Var, j0f.e(-1, -2, 87));
        }
        rt7.f(this.a).b(this, rt7.z0);
        rt7.f(this.a).b(this, rt7.D0);
        boolean z3 = ef4.j;
        if (!z) {
            sw6.d0(this.a).D(5);
            sw6.d0(this.a).y();
            sw6.d0(this.a).Y0(true, true, false, 0);
        }
        sw6.d0(this.a).D(0);
        sw6.d0(this.a).Y0(false, true, false, 0);
        sw6.d0(this.a).Y0(false, true, false, 2);
        sw6.d0(this.a).Y0(false, true, false, 7);
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        xy3 xy3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof ty3) {
                xy3 xy3Var2 = ((ty3) view).f;
                if (xy3Var2 != null) {
                    pl.v1(xy3Var2.e);
                }
            } else if ((view instanceof ny3) && (xy3Var = ((ny3) view).d) != null) {
                pl.v1(xy3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new en3((Object) this, i, (byte) 4))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            cz3 cz3Var = (cz3) obj;
            boolean z0 = cz3Var.f.z0(6);
            ArrayList arrayList2 = cz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((yy3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new zy3(cz3Var, 6, R.drawable.filled_widget_captions, ag6.M0(2131744038, null)));
                } else {
                    arrayList2.remove(i2);
                }
                cz3Var.requestLayout();
                cz3Var.invalidate();
            }
        }
    }

    public final void E0(gkc gkcVar) {
        this.w1 = gkcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof ty3) {
                sy3 sy3Var = ((ty3) view).c;
                if (sy3Var.I == null) {
                    sy3Var.D(null);
                }
            }
        }
    }

    @Override // ly0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? pl.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.z0;
        int i4 = rt7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof ty3) {
                    ty3 ty3Var = (ty3) view;
                    if (i == i4 || ((ty3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (ty3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        sy3 sy3Var = ty3Var.c;
                        if (sy3Var.I == null) {
                            sy3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        rt7.f(this.a).n(this, rt7.z0);
        rt7.f(this.a).n(this, rt7.D0);
        B0();
        super.dismiss();
        boolean z = ef4.j;
    }

    @Override // ly0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (v0 = lvb.v0(lvb.h5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.r1 = v0;
            t0(v0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    @Override // ly0
    public final boolean z() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}

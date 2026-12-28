// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class v04 extends dz0 implements uv7 {
    public static int B1 = 1;
    public final ArrayList A1;
    public String k1;
    public int l1;
    public final tz3 m1;
    public final uz3 n1;
    public final ms1 o1;
    public final u04 p1;
    public float q1;
    public final boolean r1;
    public final boolean s1;
    public boolean t1;
    public int u1;
    public iz4 v1;
    public float w1;
    public z7f x1;
    public q51 y1;
    public e8f z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(wie wieVar, Context context, boolean z, boolean z2) {
        super(1, wieVar, context, true);
        byte b = 1;
        this.k1 = null;
        this.l1 = -1;
        this.m1 = new tz3();
        this.n1 = new uz3();
        this.q1 = -1.0f;
        this.A1 = new ArrayList();
        this.r1 = z;
        this.s1 = z2;
        this.I = true;
        E(aje.u0(aje.b5, wieVar));
        this.u1 = this.I0;
        this.w = true;
        byte b2 = 0;
        w0(false);
        this.b = new wz3(this, context);
        ms1 ms1Var = new ms1((byte) 2, context, this);
        this.o1 = ms1Var;
        ms1Var.b = z ? 0 : B1;
        ms1Var.setAdapter(new vz3(this, z, context));
        this.b.addView(ms1Var, nqh.e(-1, -1, 87));
        new n46(this.b, false, new sz3(this, b2));
        if (!z) {
            u04 u04Var = new u04(context);
            this.p1 = u04Var;
            u04Var.K = new sz3(this, b);
            u04Var.J = ms1Var.b;
            u04Var.invalidate();
            this.b.addView(u04Var, nqh.e(-1, -2, 87));
        }
        yv7.f(this.a).b(this, yv7.z0);
        yv7.f(this.a).b(this, yv7.D0);
        boolean z3 = tg4.j;
        if (!z) {
            sy6.e0(this.a).E(5);
            sy6.e0(this.a).z();
            sy6.e0(this.a).Z0(true, true, false, 0);
        }
        sy6.e0(this.a).E(0);
        sy6.e0(this.a).Z0(false, true, false, 0);
        sy6.e0(this.a).Z0(false, true, false, 2);
        sy6.e0(this.a).Z0(false, true, false, 7);
    }

    public boolean A0(Integer num) {
        return num.intValue() != 6;
    }

    public boolean B0(Runnable runnable) {
        return true;
    }

    public final void C0() {
        o04 o04Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(ib.w).start();
        for (View view : this.o1.getViewPages()) {
            if (view instanceof k04) {
                o04 o04Var2 = ((k04) view).f;
                if (o04Var2 != null) {
                    nm.x1(o04Var2.e);
                }
            } else if ((view instanceof e04) && (o04Var = ((e04) view).d) != null) {
                nm.x1(o04Var.e);
            }
        }
    }

    public final void D0(int i) {
        if (z0(Integer.valueOf(i))) {
            if ((i != 1 || B0(new k23((Object) this, i, (byte) 5))) && ((Boolean) this.z1.a(Integer.valueOf(i))).booleanValue()) {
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
            t04 t04Var = (t04) obj;
            boolean A0 = t04Var.f.A0(6);
            ArrayList arrayList2 = t04Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((p04) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new q04(t04Var, 6, R.drawable.filled_widget_captions, ki6.M0(2131743893, null)));
                } else {
                    arrayList2.remove(i2);
                }
                t04Var.requestLayout();
                t04Var.invalidate();
            }
        }
    }

    public final void F0(e8f e8fVar) {
        this.z1 = e8fVar;
        for (View view : this.o1.getViewPages()) {
            if (view instanceof k04) {
                j04 j04Var = ((k04) view).c;
                if (j04Var.L == null) {
                    j04Var.D(null);
                }
            }
        }
    }

    @Override // dz0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? nm.q.y : (int) (this.b.getMeasuredHeight() - this.o1.getY());
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.z0;
        int i4 = yv7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.o1.getViewPages()) {
                if (view instanceof k04) {
                    k04 k04Var = (k04) view;
                    if (i == i4 || ((k04Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (k04Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        j04 j04Var = k04Var.c;
                        if (j04Var.L == null) {
                            j04Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        yv7.f(this.a).n(this, yv7.z0);
        yv7.f(this.a).n(this, yv7.D0);
        C0();
        super.dismiss();
        boolean z = tg4.j;
    }

    @Override // dz0
    public final void m0() {
        int u0;
        super.m0();
        try {
            if (this.H0 >= 0 || this.I0 != this.u1 || (u0 = aje.u0(aje.b5, this.K0)) == this.I0) {
                return;
            }
            this.I0 = u0;
            this.u1 = u0;
            u0(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0
    public final boolean z() {
        return this.o1.getTranslationY() >= ((float) ((int) this.q1));
    }

    public boolean z0(Integer num) {
        return true;
    }
}

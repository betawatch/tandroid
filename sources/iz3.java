// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class iz3 extends qy0 implements ut7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final fy3 j1;
    public final gy3 k1;
    public final os1 l1;
    public final hz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public ox4 s1;
    public float t1;
    public ikc u1;
    public d51 v1;
    public nkc w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iz3(nvb nvbVar, Context context, boolean z, boolean z2) {
        super(1, nvbVar, context, true);
        byte b = 1;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new fy3();
        this.k1 = new gy3();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        G(svb.w0(svb.h5, nvbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new iy3(this, context);
        os1 os1Var = new os1((byte) 2, context, this);
        this.l1 = os1Var;
        os1Var.b = z ? 0 : y1;
        os1Var.setAdapter(new hy3(this, z, context));
        this.b.addView(os1Var, n0f.e(-1, -1, 87));
        new c26(this.b, false, new ey3(this, b2));
        if (!z) {
            hz3 hz3Var = new hz3(context);
            this.m1 = hz3Var;
            hz3Var.H = new ey3(this, b);
            hz3Var.G = os1Var.b;
            hz3Var.invalidate();
            this.b.addView(hz3Var, n0f.e(-1, -2, 87));
        }
        yt7.f(this.a).b(this, yt7.z0);
        yt7.f(this.a).b(this, yt7.D0);
        boolean z3 = if4.j;
        if (!z) {
            yw6.d0(this.a).D(5);
            yw6.d0(this.a).y();
            yw6.d0(this.a).Y0(true, true, false, 0);
        }
        yw6.d0(this.a).D(0);
        yw6.d0(this.a).Y0(false, true, false, 0);
        yw6.d0(this.a).Y0(false, true, false, 2);
        yw6.d0(this.a).Y0(false, true, false, 7);
    }

    @Override // qy0
    public final boolean A() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        bz3 bz3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(jb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof xy3) {
                bz3 bz3Var2 = ((xy3) view).f;
                if (bz3Var2 != null) {
                    ul.v1(bz3Var2.e);
                }
            } else if ((view instanceof ry3) && (bz3Var = ((ry3) view).d) != null) {
                ul.v1(bz3Var.e);
            }
        }
    }

    public final void C0(int i) {
        if (y0(Integer.valueOf(i))) {
            if ((i != 1 || A0(new kn3((Object) this, i, (byte) 4))) && ((Boolean) this.w1.a(Integer.valueOf(i))).booleanValue()) {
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
            gz3 gz3Var = (gz3) obj;
            boolean z0 = gz3Var.f.z0(6);
            ArrayList arrayList2 = gz3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((cz3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new dz3(gz3Var, 6, R.drawable.filled_widget_captions, fg6.M0(2131744039, null)));
                } else {
                    arrayList2.remove(i2);
                }
                gz3Var.requestLayout();
                gz3Var.invalidate();
            }
        }
    }

    public final void E0(nkc nkcVar) {
        this.w1 = nkcVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof xy3) {
                wy3 wy3Var = ((xy3) view).c;
                if (wy3Var.I == null) {
                    wy3Var.D(null);
                }
            }
        }
    }

    @Override // qy0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? ul.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.z0;
        int i4 = yt7.D0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof xy3) {
                    xy3 xy3Var = (xy3) view;
                    if (i == i4 || ((xy3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (xy3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        wy3 wy3Var = xy3Var.c;
                        if (wy3Var.I == null) {
                            wy3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        yt7.f(this.a).n(this, yt7.z0);
        yt7.f(this.a).n(this, yt7.D0);
        B0();
        super.dismiss();
        boolean z = if4.j;
    }

    @Override // qy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (w0 = svb.w0(svb.h5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = w0;
            this.r1 = w0;
            t0(w0);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}

// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class cz3 extends ky0 implements as7 {
    public static int y1 = 1;
    public String h1;
    public int i1;
    public final zx3 j1;
    public final ay3 k1;
    public final is1 l1;
    public final bz3 m1;
    public float n1;
    public final boolean o1;
    public final boolean p1;
    public boolean q1;
    public int r1;
    public zw4 s1;
    public float t1;
    public mic u1;
    public x41 v1;
    public ric w1;
    public final ArrayList x1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz3(stb stbVar, Context context, boolean z, boolean z2) {
        super(1, stbVar, context, true);
        byte b = 1;
        this.h1 = null;
        this.i1 = -1;
        this.j1 = new zx3();
        this.k1 = new ay3();
        this.n1 = -1.0f;
        this.x1 = new ArrayList();
        this.o1 = z;
        this.p1 = z2;
        this.F = true;
        H(xtb.v0(xtb.h5, stbVar));
        this.r1 = this.F0;
        this.w = true;
        byte b2 = 0;
        v0(false);
        this.b = new cy3(this, context);
        is1 is1Var = new is1((byte) 2, context, this);
        this.l1 = is1Var;
        is1Var.b = z ? 0 : y1;
        is1Var.setAdapter(new by3(this, z, context));
        this.b.addView(is1Var, tye.e(-1, -1, 87));
        new n16(this.b, false, new yx3(this, b2));
        if (!z) {
            bz3 bz3Var = new bz3(context);
            this.m1 = bz3Var;
            bz3Var.H = new yx3(this, b);
            bz3Var.G = is1Var.b;
            bz3Var.invalidate();
            this.b.addView(bz3Var, tye.e(-1, -2, 87));
        }
        es7.f(this.a).b(this, es7.x0);
        es7.f(this.a).b(this, es7.B0);
        boolean z3 = ve4.j;
        if (!z) {
            hw6.d0(this.a).D(5);
            hw6.d0(this.a).y();
            hw6.d0(this.a).Y0(true, true, false, 0);
        }
        hw6.d0(this.a).D(0);
        hw6.d0(this.a).Y0(false, true, false, 0);
        hw6.d0(this.a).Y0(false, true, false, 2);
        hw6.d0(this.a).Y0(false, true, false, 7);
    }

    public boolean A0(Runnable runnable) {
        return true;
    }

    public final void B0() {
        vy3 vy3Var;
        this.d = false;
        this.c.animate().translationY(0.0f).setDuration(250L).setInterpolator(hb.w).start();
        for (View view : this.l1.getViewPages()) {
            if (view instanceof ry3) {
                vy3 vy3Var2 = ((ry3) view).f;
                if (vy3Var2 != null) {
                    ol.u1(vy3Var2.e);
                }
            } else if ((view instanceof ly3) && (vy3Var = ((ly3) view).d) != null) {
                ol.u1(vy3Var.e);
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
            az3 az3Var = (az3) obj;
            boolean z0 = az3Var.f.z0(6);
            ArrayList arrayList2 = az3Var.c;
            int size2 = arrayList2.size();
            int i2 = -1;
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList2.size()) {
                    break;
                }
                byte b = ((wy3) arrayList2.get(i3)).a;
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
                    arrayList2.add(size2, new xy3(az3Var, 6, R.drawable.filled_widget_captions, pf6.M0(2131744083, null)));
                } else {
                    arrayList2.remove(i2);
                }
                az3Var.requestLayout();
                az3Var.invalidate();
            }
        }
    }

    public final void E0(ric ricVar) {
        this.w1 = ricVar;
        for (View view : this.l1.getViewPages()) {
            if (view instanceof ry3) {
                qy3 qy3Var = ((ry3) view).c;
                if (qy3Var.I == null) {
                    qy3Var.D(null);
                }
            }
        }
    }

    @Override // ky0
    public final int L() {
        return this.b.getMeasuredHeight() <= 0 ? ol.q.y : (int) (this.b.getMeasuredHeight() - this.l1.getY());
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.x0;
        int i4 = es7.B0;
        if (i == i3 || i == i4) {
            for (View view : this.l1.getViewPages()) {
                if (view instanceof ry3) {
                    ry3 ry3Var = (ry3) view;
                    if (i == i4 || ((ry3Var.a == 0 && ((Integer) objArr[0]).intValue() == 5) || (ry3Var.a == 1 && ((Integer) objArr[0]).intValue() == 0))) {
                        qy3 qy3Var = ry3Var.c;
                        if (qy3Var.I == null) {
                            qy3Var.D(null);
                        }
                    }
                }
            }
        }
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        es7.f(this.a).n(this, es7.x0);
        es7.f(this.a).n(this, es7.B0);
        B0();
        super.dismiss();
        boolean z = ve4.j;
    }

    @Override // ky0
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.E0 >= 0 || this.F0 != this.r1 || (v0 = xtb.v0(xtb.h5, this.H0)) == this.F0) {
                return;
            }
            this.F0 = v0;
            this.r1 = v0;
            t0(v0);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    public boolean y0(Integer num) {
        return true;
    }

    @Override // ky0
    public final boolean z() {
        return this.l1.getTranslationY() >= ((float) ((int) this.n1));
    }

    public boolean z0(Integer num) {
        return num.intValue() != 6;
    }
}

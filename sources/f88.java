// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f88 implements iy1, n59 {
    public final /* synthetic */ f98 a;

    public /* synthetic */ f88(f98 f98Var) {
        this.a = f98Var;
    }

    @Override // iy1
    public final boolean A0(long j) {
        f98 f98Var = this.a;
        e98 e98Var = f98Var.s1;
        i0d i0dVar = e98Var.a;
        if (i0dVar != null && (kdi.a(i0dVar) instanceof hfc)) {
            wke wkeVar = new wke();
            wkeVar.call = ((hfc) kdi.a(e98Var.a)).call;
            wkeVar.send_as = rd7.w1(f98Var.g2).n1(j);
            ConnectionsManager.getInstance(f98Var.g2).sendRequest(wkeVar, null);
            gb6 gb6Var = f98Var.n0.E0;
            if (gb6Var != null) {
                ylc C1 = rd7.w1(f98Var.g2).C1(j);
                lwb lwbVar = gb6Var.s;
                if (lwbVar != null) {
                    lwbVar.flags = TLObject.setFlag(lwbVar.flags, TLObject.FLAG_21, true);
                    gb6Var.s.default_send_as = C1;
                }
            }
            f98Var.b0(true);
            f98Var.F1.Q2(true);
            f98Var.F1.Q(true);
            f98Var.W0(false);
        }
        return true;
    }

    @Override // iy1
    public final boolean C0() {
        s sVar = this.a.n2;
        return sVar != null && sVar.z();
    }

    @Override // n59
    public final void D0() {
        ((n9b) this.a.u1).b(false);
    }

    @Override // iy1
    public final void E0(CharSequence charSequence, boolean z, boolean z2) {
        f98 f98Var = this.a;
        if (f98Var.H2 == null) {
            g88 g88Var = new g88(f98Var, f98Var.getContext(), f98Var.f1, f98Var.n0.f, f98Var.f0);
            f98Var.H2 = g88Var;
            g88Var.p(new h88(f98Var));
            f98Var.addView(f98Var.H2, f2i.e(-1, -1, 83));
        }
        if (f98Var.H2.getAdapter() != null) {
            f98Var.H2.setDialogId(f98Var.f1);
            boolean z3 = f98Var.s1.f;
            g88 g88Var2 = f98Var.H2;
            if (z3) {
                u27 adapter = g88Var2.getAdapter();
                if (adapter.n0 == 0 && adapter.y0 == 0 && adapter.x0 == 0 && adapter.I0 == 0) {
                    adapter.A0 = null;
                    adapter.J = null;
                    ArrayList arrayList = adapter.E0;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                    ArrayList arrayList2 = adapter.V;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    }
                    adapter.X = null;
                    adapter.Y = null;
                    ArrayList arrayList3 = adapter.y;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                    ArrayList arrayList4 = adapter.M;
                    if (arrayList4 != null) {
                        arrayList4.clear();
                    }
                    ArrayList arrayList5 = adapter.N;
                    if (arrayList5 != null) {
                        arrayList5.clear();
                    }
                    ArrayList arrayList6 = adapter.Q;
                    if (arrayList6 != null) {
                        arrayList6.clear();
                    }
                    ArrayList arrayList7 = adapter.R;
                    if (arrayList7 != null) {
                        arrayList7.clear();
                    }
                    adapter.f();
                }
            } else {
                u27 adapter2 = g88Var2.getAdapter();
                rd7.w1(f98Var.g2).b2(Long.valueOf(f98Var.f1));
                jlb O0 = rd7.w1(f98Var.g2).O0(Long.valueOf(-f98Var.f1));
                adapter2.getClass();
                adapter2.p0 = O0;
                f98Var.H2.getAdapter().U(charSequence, f98Var.F1.getCursorPosition(), null, false, false);
            }
        }
        f98Var.invalidate();
    }

    @Override // iy1
    public final void F0() {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.Z();
        }
    }

    @Override // iy1
    public final boolean G0() {
        w8d b2;
        f98 f98Var = this.a;
        return (f98Var.f1 < 0 || (b2 = rd7.w1(f98Var.g2).b2(Long.valueOf(f98Var.f1))) == null || hif.D(b2) || b2.bot) ? false : true;
    }

    @Override // iy1
    public final void H0() {
        this.a.B0();
    }

    @Override // iy1
    public final void L0() {
        this.a.requestLayout();
    }

    @Override // iy1
    public final void P(CharSequence charSequence, boolean z, int i, int i2, long j) {
        f98 f98Var = this.a;
        if (f98Var.k2) {
            pm.i3(new uu((Object) this, j, (byte) 24), 200L);
        } else {
            f98Var.U(j <= 0);
        }
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        f98 f98Var = this.a;
        if (z) {
            sk.X(f98Var.g2, f98Var.f1, 1, new jv1(this, z, a69Var, view));
        } else {
            f98Var.X(new uc7(this, view, a69Var, z, z2));
        }
    }

    @Override // iy1
    public final ohd S() {
        gb6 gb6Var;
        f98 f98Var = this.a;
        if (!f98Var.s1.f) {
            return null;
        }
        v9b v9bVar = f98Var.n0;
        if (v9bVar != null && (gb6Var = v9bVar.E0) != null) {
            if (gb6Var.s == null ? false : !r0.messages_enabled) {
                return null;
            }
        }
        return f98Var.r3;
    }

    @Override // iy1
    public final boolean T0() {
        return false;
    }

    @Override // iy1
    public final void Z(float f, int i) {
        s sVar = this.a.n2;
        if (sVar != null) {
            sVar.n(f, i);
        }
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // n59
    public final boolean b0() {
        return this.a.A0();
    }

    @Override // n59
    public final boolean e1() {
        return false;
    }

    @Override // iy1
    public final bu1 g0() {
        return null;
    }

    @Override // iy1
    public final boolean j0() {
        return true;
    }

    @Override // iy1
    public final void p1() {
        String str;
        f98 f98Var = this.a;
        if (f98Var.i1) {
            f98Var.S0();
            return;
        }
        if (f98Var.A2 == null) {
            zh5 zh5Var = new zh5(9, f98Var.f0, f98Var.getContext(), false);
            f98Var.A2 = zh5Var;
            zh5Var.setVisibility(8);
            f98Var.addView(f98Var.A2, f2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
        }
        long j = f98Var.f1;
        int i = f98Var.g2;
        if (j >= 0) {
            str = hif.k(rd7.w1(i).b2(Long.valueOf(f98Var.f1)), true);
        } else {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-f98Var.f1));
            str = O0 != null ? O0.title : "";
        }
        f98Var.A2.setText(pm.X2(md6.a0(null, null, f98Var.F1.g1 ? 2131742945 : 2131742867, str)));
        f98Var.A2.c(f98Var.F1.getAudioVideoButtonContainer());
    }

    @Override // iy1
    public final void r1(int i, int i2, int i3, long j, long j2, boolean z) {
        f98 f98Var = this.a;
        boolean z2 = false;
        if (f98Var.n2 == null && CameraView.isCameraAllowed()) {
            f98Var.n2 = new s(f98Var.getContext(), new k88(f98Var), f98Var.f0, false);
            f98Var.addView(f98Var.n2, Math.min(f98Var.indexOfChild(f98Var.F1.getRecordCircle()), f98Var.indexOfChild(f98Var.F1.G2)), f2i.e(-1, -1, 51));
        }
        s sVar = f98Var.n2;
        if (sVar != null) {
            if (i == 0) {
                sVar.O();
                return;
            }
            if (i == 1 || i == 3 || i == 4) {
                sVar.K(i, i2, i3, j, j2, z);
                return;
            }
            if (i == 2) {
                z2 = true;
            } else if (i != 5) {
                return;
            }
            sVar.l(z2);
        }
    }

    @Override // iy1
    public final boolean s() {
        return false;
    }

    @Override // iy1
    public final int v0() {
        return this.a.getHeight();
    }

    @Override // iy1
    public final int w() {
        return 0;
    }

    @Override // iy1
    public final i0d w0() {
        return this.a.s1.a;
    }

    @Override // iy1
    public final void y1() {
        this.a.D0();
    }

    @Override // iy1
    public final ylc z() {
        gb6 gb6Var;
        v9b v9bVar = this.a.n0;
        if (v9bVar == null || (gb6Var = v9bVar.E0) == null) {
            return null;
        }
        if (gb6Var.s == null ? false : !r0.messages_enabled) {
            return null;
        }
        return gb6Var.l();
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        f98 f98Var = this.a;
        Paint paint = f98Var.R1;
        sq sqVar = f98Var.t1;
        float f4 = -f2;
        float f5 = -f3;
        sqVar.m(f4, f5, f98Var.getMeasuredWidth() + f4, f98Var.getMeasuredHeight() + f5);
        if (f > 0.0f) {
            canvas.drawRoundRect(rectF, f, f, (Paint) sqVar.a);
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, (Paint) sqVar.a);
            canvas.drawRect(rectF, paint);
        }
    }

    @Override // iy1
    public final void A() {
    }

    @Override // iy1
    public final void H() {
    }

    @Override // iy1
    public final void I0() {
    }

    @Override // iy1
    public final void M() {
    }

    @Override // iy1
    public final void X0() {
    }

    @Override // iy1
    public final void Z0() {
    }

    @Override // iy1
    public final void c0() {
    }

    @Override // iy1
    public final void e0() {
    }

    @Override // iy1
    public final void h1() {
    }

    @Override // iy1
    public final void i0() {
    }

    @Override // iy1
    public final void k0() {
    }

    @Override // iy1
    public final void l() {
    }

    @Override // iy1
    public final void n0() {
    }

    @Override // iy1
    public final void p() {
    }

    @Override // iy1
    public final void p0() {
    }

    @Override // iy1
    public final void s1() {
    }

    @Override // iy1
    public final void v1() {
    }

    @Override // iy1
    public final void B(float f) {
    }

    @Override // iy1
    public final void D(boolean z) {
    }

    @Override // iy1
    public final void S0(CharSequence charSequence) {
    }

    @Override // iy1
    public final void d0(boolean z) {
    }

    @Override // iy1
    public final void j1(int i) {
    }

    @Override // iy1
    public final void q1(boolean z) {
    }

    @Override // iy1
    public final void r0(int i) {
    }

    @Override // iy1
    public final void R0(View view, CharSequence charSequence, boolean z) {
    }
}

// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class faa extends wz0 implements zu7 {
    public final int O1;
    public final j5b P1;
    public final HashSet Q1;
    public final z94 R1;
    public final FrameLayout S1;
    public final l61 T1;
    public wz5 U1;
    public final s45 V1;
    public final s45 W1;
    public bic X1;
    public yv5 Y1;
    public boolean Z1;
    public int a2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public faa(e eVar, long j, int i, r71 r71Var) {
        super(r3, eVar, new vz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        vz0 vz0Var = new vz0();
        vz0Var.f = 2;
        vz0Var.b = 3;
        vz0Var.g = eVar.getResourceProvider();
        this.Q1 = new HashSet();
        this.Y1 = yv5.e;
        Context context = getContext();
        s45 s45Var = new s45();
        this.V1 = s45Var;
        s45Var.a(nwb.w0(nwb.d6, this.H0));
        sm0 sm0Var = new sm0(s45Var, s45Var, s45Var);
        s45 s45Var2 = new s45();
        this.W1 = s45Var2;
        int i2 = nwb.a7;
        s45Var2.a(nwb.w0(i2, this.H0));
        sm0 sm0Var2 = new sm0(s45Var2, s45Var2, s45Var2);
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        o0(nwb.w0(i2, this.H0));
        O0();
        this.O1 = i;
        this.P1 = new j5b(this.a, j, true);
        this.k1.setActionBarMenuOnItemClick(new eaa(this, this.k1.x().a(1, R.drawable.ic_ab_other), j));
        l61 l61Var = new l61(this.H0, getContext(), true);
        this.T1 = l61Var;
        l61Var.i(kh6.M0(2131750202, null), false, true);
        l61Var.setEnabled(false);
        l61Var.setStateListAnimator(null);
        l61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.S1 = frameLayout;
        int i3 = this.s0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(l61Var, k1f.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new px8(this, r71Var, (byte) 11));
        qm0 c = sm0Var.c(frameLayout2, null, false);
        c.q(v2e.j(this.H0));
        c.s(bm.M(28.0f));
        c.r(bm.M(5.0f));
        frameLayout2.setBackground(c);
        w7f.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, k1f.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        zm0 zm0Var = new zm0(sm0Var2.c(frameLayout, null, false));
        zm0Var.b(bm.M(40.0f), true);
        zm0Var.H = dv7.w3;
        frameLayout.setBackground(zm0Var);
        this.b.addView(frameLayout, k1f.e(-1, -2, 80));
        getContext();
        z94 z94Var = new z94(3, false);
        this.R1 = z94Var;
        z94Var.O = new ls1(this, (byte) 15);
        this.j1.setPadding(bm.M(9.0f) + this.s0, 0, bm.M(9.0f) + this.s0, 0);
        this.j1.setClipToPadding(false);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.setLayoutManager(z94Var);
        this.j1.setOnItemClickListener(new lb9(this, (byte) 6));
        this.j1.j(new no7(this, (byte) 20));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        this.X1.O(true);
        dv7.f(this.a).b(this, dv7.J3);
        T0();
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, false, new mq8(this, (byte) 20), this.H0);
        this.X1 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return kh6.M0(2131750201, null);
    }

    public final void T0() {
        this.j1.setPadding(bm.M(9.0f) + this.Y1.a + this.s0, 0, bm.M(9.0f) + this.Y1.c + this.s0, this.Y1.d);
        yv5 yv5Var = this.Y1;
        int i = yv5Var.a;
        int i2 = this.s0;
        int i3 = yv5Var.c + i2;
        int i4 = yv5Var.d;
        this.S1.setPadding(i + i2, 0, i3, i4);
    }

    public final boolean U0() {
        hf9 hf9Var = this.j1;
        if (hf9Var != null && hf9Var.H) {
            for (int i = 0; i < hf9Var.getChildCount(); i++) {
                if (hf9Var.getChildAt(i) instanceof bo4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // vy0
    public final sbd V(sbd sbdVar) {
        this.Y1 = bm.I0(sbdVar, false);
        T0();
        return sbd.b;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bic bicVar;
        if (i != dv7.J3 || (bicVar = this.X1) == null) {
            return;
        }
        bicVar.O(true);
        if (U0()) {
            this.P1.a();
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        dv7.f(this.a).n(this, dv7.J3);
        super.dismiss();
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            s45 s45Var = this.V1;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.d6, this.H0));
            }
            s45 s45Var2 = this.W1;
            if (s45Var2 != null) {
                s45Var2.a(nwb.w0(nwb.a7, this.H0));
            }
            int w0 = nwb.w0(nwb.a7, this.H0);
            if (this.Z1 && w0 == this.a2) {
                return;
            }
            this.Z1 = true;
            this.a2 = w0;
            o0(w0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}

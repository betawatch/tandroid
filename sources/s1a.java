// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s1a extends nz0 implements fq7 {
    public final int R1;
    public final eva S1;
    public final HashSet T1;
    public final p74 U1;
    public final FrameLayout V1;
    public final e61 W1;
    public uv5 X1;
    public final k25 Y1;
    public final k25 Z1;
    public jgf a2;
    public wr5 b2;
    public boolean c2;
    public int d2;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public s1a(e eVar, long j, int i, j71 j71Var) {
        super(r3, eVar, new mz0(r4));
        Activity parentActivity = eVar.getParentActivity();
        mz0 mz0Var = new mz0();
        mz0Var.f = 2;
        mz0Var.b = 3;
        mz0Var.g = eVar.getResourceProvider();
        this.T1 = new HashSet();
        this.b2 = wr5.e;
        Context context = getContext();
        k25 k25Var = new k25();
        this.Y1 = k25Var;
        k25Var.a(eve.u0(eve.X5, this.K0));
        bn0 bn0Var = new bn0(k25Var, k25Var, k25Var);
        k25 k25Var2 = new k25();
        this.Z1 = k25Var2;
        int i2 = eve.U6;
        k25Var2.a(eve.u0(i2, this.K0));
        bn0 bn0Var2 = new bn0(k25Var2, k25Var2, k25Var2);
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        p0(eve.u0(i2, this.K0));
        P0();
        this.R1 = i;
        this.S1 = new eva(this.a, j, true);
        this.n1.setActionBarMenuOnItemClick(new r1a(this, this.n1.y().a(1, R.drawable.ic_ab_other), j));
        e61 e61Var = new e61(this.K0, getContext(), true);
        this.W1 = e61Var;
        e61Var.i(md6.M0(2131750128, null), false, true);
        e61Var.setEnabled(false);
        e61Var.setStateListAnimator(null);
        e61Var.f();
        FrameLayout frameLayout = new FrameLayout(context);
        this.V1 = frameLayout;
        int i3 = this.v0;
        frameLayout.setPadding(i3, 0, i3, 0);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(e61Var, f2i.c(-1.0f, -1));
        frameLayout2.setOnClickListener(new pr8(this, j71Var, (byte) 9));
        zm0 c = bn0Var.c(frameLayout2, null, false);
        c.q(n3h.j(this.K0));
        c.s(pm.M(28.0f));
        c.r(pm.M(5.0f));
        frameLayout2.setBackground(c);
        bai.b(frameLayout2, 0.02f, 1.5f);
        frameLayout.addView(frameLayout2, f2i.d(-1, 64.0f, 80, 4.0f, 0.0f, 4.0f, 0.0f));
        in0 in0Var = new in0(bn0Var2.c(frameLayout, null, false));
        in0Var.b(pm.M(40.0f), true);
        in0Var.K = jq7.w3;
        frameLayout.setBackground(in0Var);
        this.b.addView(frameLayout, f2i.e(-1, -2, 80));
        getContext();
        p74 p74Var = new p74(3, false);
        this.U1 = p74Var;
        p74Var.O = new rv(this, (byte) 19);
        this.m1.setPadding(pm.M(9.0f) + this.v0, 0, pm.M(9.0f) + this.v0, 0);
        this.m1.setClipToPadding(false);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(p74Var);
        this.m1.setOnItemClickListener(new k09(this, (byte) 7));
        this.m1.l(new d67(this, (byte) 24));
        wb3 wb3Var = new wb3();
        wb3Var.m = false;
        wb3Var.C = false;
        wb3Var.o(q33.h);
        wb3Var.n(350L);
        this.m1.setItemAnimator(wb3Var);
        this.a2.O(true);
        jq7.f(this.a).b(this, jq7.M3);
        U0();
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, false, new uk8(this, (byte) 20), this.K0);
        this.a2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131750127, null);
    }

    public final void U0() {
        this.m1.setPadding(pm.M(9.0f) + this.b2.a + this.v0, 0, pm.M(9.0f) + this.b2.c + this.v0, this.b2.d);
        wr5 wr5Var = this.b2;
        int i = wr5Var.a;
        int i2 = this.v0;
        int i3 = wr5Var.c + i2;
        int i4 = wr5Var.d;
        this.V1.setPadding(i + i2, 0, i3, i4);
    }

    @Override // ny0
    public final mbg V(mbg mbgVar) {
        this.b2 = pm.J0(mbgVar, false);
        U0();
        return mbg.b;
    }

    public final boolean V0() {
        a89 a89Var = this.m1;
        if (a89Var != null && a89Var.K) {
            for (int i = 0; i < a89Var.getChildCount(); i++) {
                if (a89Var.getChildAt(i) instanceof fl4) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jgf jgfVar;
        if (i != jq7.M3 || (jgfVar = this.a2) == null) {
            return;
        }
        jgfVar.O(true);
        if (V0()) {
            this.S1.a();
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        jq7.f(this.a).n(this, jq7.M3);
        super.dismiss();
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            k25 k25Var = this.Y1;
            if (k25Var != null) {
                k25Var.a(eve.u0(eve.X5, this.K0));
            }
            k25 k25Var2 = this.Z1;
            if (k25Var2 != null) {
                k25Var2.a(eve.u0(eve.U6, this.K0));
            }
            int u0 = eve.u0(eve.U6, this.K0);
            if (this.c2 && u0 == this.d2) {
                return;
            }
            this.c2 = true;
            this.d2 = u0;
            p0(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}

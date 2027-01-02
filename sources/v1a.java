// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class v1a extends nz0 implements fq7 {
    public final p74 R1;
    public final e61 S1;
    public final g3b T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public jgf X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v1a(e eVar, long j, int i, ho7 ho7Var) {
        super(r2, eVar, new mz0(r3));
        Activity parentActivity = eVar.getParentActivity();
        mz0 mz0Var = new mz0();
        mz0Var.a = false;
        mz0Var.c = false;
        mz0Var.f = 2;
        mz0Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        g3b z = rd7.w1(eVar.getCurrentAccount()).S1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = pm.M(12.0f);
        D();
        P0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        fwe.h(eve.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, f2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        fwe.h(eve.X6, this.K0, view);
        frameLayout.addView(view, f2i.a(-1.0f, 1.0f / pm.p, 55));
        e61 e61Var = new e61(this.K0, getContext(), true);
        this.S1 = e61Var;
        e61Var.i(md6.M0(2131744181, null), false, true);
        e61Var.setEnabled(false);
        e61Var.setOnClickListener(new pr8(this, ho7Var, (byte) 11));
        frameLayout.addView(e61Var, f2i.d(-1, 48.0f, jq7.D1, 10.0f, (1.0f / pm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        p74 p74Var = new p74(i, false);
        this.R1 = p74Var;
        p74Var.O = new rv(this, (byte) 20);
        a89 a89Var = this.m1;
        int i3 = this.v0;
        a89Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(p74Var);
        this.m1.setOnItemClickListener(new k09(this, (byte) 8));
        this.m1.setOnItemLongClickListener(new mr9(this, (byte) 5));
        this.m1.setOnScrollListener(new d67(this, (byte) 25));
        this.X1.O(true);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, false, new uk8(this, (byte) 21), this.K0);
        this.X1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131744181, null);
    }

    public final void U0() {
        p74 p74Var = this.R1;
        int K0 = p74Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(p74Var.M0() - K0) + 1;
        g3b g3bVar = this.T1;
        if (g3bVar != null) {
            int i = K0 + abs;
            int i2 = g3bVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                g3bVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean V0(int i, View view) {
        zef G;
        jgf jgfVar = this.X1;
        if (jgfVar == null || i == 0 || (G = jgfVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof n57) {
            n57 n57Var = (n57) obj;
            int j1 = n57Var.j1();
            Integer valueOf = Integer.valueOf(j1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(j1));
                G.e = false;
                ((bha) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(j1), n57Var.l);
                G.e = true;
                ((bha) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            e61 e61Var = this.S1;
            e61Var.setEnabled(z);
            e61Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.G5 && ((g3b) objArr[0]) == this.T1) {
            this.X1.O(false);
            U0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        jq7.f(this.a).b(this, jq7.G5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        jq7.f(this.a).n(this, jq7.G5);
    }
}

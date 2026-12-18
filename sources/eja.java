// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashMap;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class eja extends k01 implements r18 {
    public final zd4 R1;
    public final f71 S1;
    public final onb T1;
    public final HashMap U1;
    public final int V1;
    public int W1;
    public ksc X1;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eja(e eVar, long j, int i, tz7 tz7Var) {
        super(r2, eVar, new j01(r3));
        Activity parentActivity = eVar.getParentActivity();
        j01 j01Var = new j01();
        j01Var.a = false;
        j01Var.c = false;
        j01Var.f = 2;
        j01Var.g = eVar.getResourceProvider();
        this.U1 = new HashMap();
        this.V1 = i;
        onb z = ep7.s1(eVar.getCurrentAccount()).O1().z(1, -1, j, true);
        this.T1 = z;
        z.p(30, false);
        this.D1 = cm.M(12.0f);
        D();
        O0();
        FrameLayout frameLayout = new FrameLayout(getContext());
        m7c.h(j6c.b5, this.K0, frameLayout);
        int i2 = this.v0;
        frameLayout.setPadding(i2, 0, i2, 0);
        this.b.addView(frameLayout, zdf.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(getContext());
        m7c.h(j6c.X6, this.K0, view);
        frameLayout.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 55));
        f71 f71Var = new f71(this.K0, getContext(), true);
        this.S1 = f71Var;
        f71Var.i(on6.M0(2131744322, null), false, true);
        f71Var.setEnabled(false);
        f71Var.setOnClickListener(new g59(this, tz7Var, (byte) 12));
        frameLayout.addView(f71Var, zdf.d(-1, 48.0f, v18.D1, 10.0f, (1.0f / cm.p) + 10.0f, 10.0f, 10.0f));
        getContext();
        zd4 zd4Var = new zd4(i, false);
        this.R1 = zd4Var;
        zd4Var.O = new ws0(this, (byte) 17);
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, 0);
        this.m1.setSelectorType(9);
        this.m1.setSelectorDrawableColor(0);
        this.m1.setLayoutManager(zd4Var);
        this.m1.setOnItemClickListener(new fj9(this, (byte) 7));
        this.m1.setOnItemLongClickListener(new dp9(this, (byte) 27));
        this.m1.setOnScrollListener(new xu7(this, (byte) 21));
        this.X1.O(true);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new zx8(this, (byte) 21), this.K0);
        this.X1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return on6.M0(2131744322, null);
    }

    public final void T0() {
        zd4 zd4Var = this.R1;
        int K0 = zd4Var.K0();
        int abs = K0 == -1 ? 0 : Math.abs(zd4Var.M0() - K0) + 1;
        onb onbVar = this.T1;
        if (onbVar != null) {
            int i = K0 + abs;
            int i2 = onbVar.i();
            int i3 = this.V1;
            if (i > i2 - i3) {
                onbVar.p(Math.min(100, Math.max(1, i3 / 2) * i3 * i3), false);
            }
        }
    }

    public final boolean U0(int i, View view) {
        zqc G;
        ksc kscVar = this.X1;
        if (kscVar == null || i == 0 || (G = kscVar.G(i - 1)) == null) {
            return false;
        }
        Object obj = G.H;
        if (obj instanceof ug7) {
            ug7 ug7Var = (ug7) obj;
            int f1 = ug7Var.f1();
            Integer valueOf = Integer.valueOf(f1);
            HashMap hashMap = this.U1;
            if (hashMap.containsKey(valueOf)) {
                hashMap.remove(Integer.valueOf(f1));
                G.e = false;
                ((p0b) view).j(false, true);
            } else {
                hashMap.put(Integer.valueOf(f1), ug7Var.l);
                G.e = true;
                ((p0b) view).j(true, true);
            }
            boolean z = !hashMap.isEmpty();
            f71 f71Var = this.S1;
            f71Var.setEnabled(z);
            f71Var.c(hashMap.size(), true);
        }
        return true;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.C5 && ((onb) objArr[0]) == this.T1) {
            this.X1.O(false);
            T0();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W1 = this.T1.o();
        v18.f(this.a).b(this, v18.C5);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.T1.z(this.W1);
        v18.f(this.a).n(this, v18.C5);
    }
}

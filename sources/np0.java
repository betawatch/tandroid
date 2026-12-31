// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class np0 implements yjf {
    public final /* synthetic */ rp0 a;
    public final /* synthetic */ wpc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ upc e;

    public /* synthetic */ np0(rp0 rp0Var, wpc wpcVar, long j, long j2, upc upcVar) {
        this.a = rp0Var;
        this.b = wpcVar;
        this.c = j;
        this.d = j2;
        this.e = upcVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        rp0 rp0Var = this.a;
        rp0Var.dismiss();
        if (this.b == null) {
            pm.i3(new e20(rp0Var, this.e, (byte) 16), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            wu1 ra = wu1.ra(this.c);
            ra.whenFullyVisible(new op0(ra, this.d, (byte) 0));
            T.presentFragment(ra);
        }
    }
}

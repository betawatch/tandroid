// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp0 implements xjf {
    public final /* synthetic */ op0 a;
    public final /* synthetic */ fpc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ dpc e;

    public /* synthetic */ kp0(op0 op0Var, fpc fpcVar, long j, long j2, dpc dpcVar) {
        this.a = op0Var;
        this.b = fpcVar;
        this.c = j;
        this.d = j2;
        this.e = dpcVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        op0 op0Var = this.a;
        op0Var.dismiss();
        if (this.b == null) {
            pm.i3(new d20(op0Var, this.e, (byte) 16), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            ku1 ra = ku1.ra(this.c);
            ra.whenFullyVisible(new lp0(ra, this.d, (byte) 0));
            T.presentFragment(ra);
        }
    }
}

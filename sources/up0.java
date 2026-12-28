// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class up0 implements d8f {
    public final /* synthetic */ yp0 a;
    public final /* synthetic */ ikc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gkc e;

    public /* synthetic */ up0(yp0 yp0Var, ikc ikcVar, long j, long j2, gkc gkcVar) {
        this.a = yp0Var;
        this.b = ikcVar;
        this.c = j;
        this.d = j2;
        this.e = gkcVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        yp0 yp0Var = this.a;
        yp0Var.dismiss();
        if (this.b == null) {
            nm.i3(new j20(yp0Var, this.e, (byte) 16), 220L);
            return;
        }
        e T = LaunchActivity.T();
        if (T != null) {
            yv1 ra = yv1.ra(this.c);
            ra.whenFullyVisible(new vp0(ra, this.d, (byte) 0));
            T.presentFragment(ra);
        }
    }
}

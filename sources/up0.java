// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class up0 implements ubf {
    public final /* synthetic */ yp0 a;
    public final /* synthetic */ anc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ymc e;

    public /* synthetic */ up0(yp0 yp0Var, anc ancVar, long j, long j2, ymc ymcVar) {
        this.a = yp0Var;
        this.b = ancVar;
        this.c = j;
        this.d = j2;
        this.e = ymcVar;
    }

    @Override // ubf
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

// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class pq1 implements kr7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ks6 b;
    public final /* synthetic */ ov1 c;
    public final /* synthetic */ ov1 d;

    public pq1(ov1 ov1Var, int i, ks6 ks6Var, ov1 ov1Var2) {
        this.d = ov1Var;
        this.a = i;
        this.b = ks6Var;
        this.c = ov1Var2;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = or7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            gl.e3(new oq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            or7.f(i3).n(this, i4);
        }
    }
}

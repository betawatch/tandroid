// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class cr1 implements nt7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pt6 b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ bw1 d;

    public cr1(bw1 bw1Var, int i, pt6 pt6Var, bw1 bw1Var2) {
        this.d = bw1Var;
        this.a = i;
        this.b = pt6Var;
        this.c = bw1Var2;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = rt7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            pl.f3(new br1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            rt7.f(i3).n(this, i4);
        }
    }
}

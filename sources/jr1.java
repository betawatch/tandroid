// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class jr1 implements qv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pv6 b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ gw1 d;

    public jr1(gw1 gw1Var, int i, pv6 pv6Var, gw1 gw1Var2) {
        this.d = gw1Var;
        this.a = i;
        this.b = pv6Var;
        this.c = gw1Var2;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = uv7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            bm.g3(new ir1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            uv7.f(i3).n(this, i4);
        }
    }
}

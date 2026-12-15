// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jr1 implements ov7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nv6 b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ gw1 d;

    public jr1(gw1 gw1Var, int i, nv6 nv6Var, gw1 gw1Var2) {
        this.d = gw1Var;
        this.a = i;
        this.b = nv6Var;
        this.c = gw1Var2;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = sv7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            bm.g3(new ir1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            sv7.f(i3).n(this, i4);
        }
    }
}

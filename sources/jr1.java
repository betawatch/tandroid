// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class jr1 implements kv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ jv6 b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ gw1 d;

    public jr1(gw1 gw1Var, int i, jv6 jv6Var, gw1 gw1Var2) {
        this.d = gw1Var;
        this.a = i;
        this.b = jv6Var;
        this.c = gw1Var2;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ov7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            bm.g3(new ir1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ov7.f(i3).n(this, i4);
        }
    }
}

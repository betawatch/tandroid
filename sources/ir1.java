// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ir1 implements ut7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vt6 b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ gw1 d;

    public ir1(gw1 gw1Var, int i, vt6 vt6Var, gw1 gw1Var2) {
        this.d = gw1Var;
        this.a = i;
        this.b = vt6Var;
        this.c = gw1Var2;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = yt7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            ul.f3(new hr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            yt7.f(i3).n(this, i4);
        }
    }
}

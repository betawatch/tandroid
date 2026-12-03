// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class cr1 implements as7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ et6 b;
    public final /* synthetic */ bw1 c;
    public final /* synthetic */ bw1 d;

    public cr1(bw1 bw1Var, int i, et6 et6Var, bw1 bw1Var2) {
        this.d = bw1Var;
        this.a = i;
        this.b = et6Var;
        this.c = bw1Var2;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = es7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            ol.e3(new br1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            es7.f(i3).n(this, i4);
        }
    }
}

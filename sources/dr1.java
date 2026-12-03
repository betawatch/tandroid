// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dr1 implements as7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ft6 b;
    public final /* synthetic */ cw1 c;
    public final /* synthetic */ cw1 d;

    public dr1(cw1 cw1Var, int i, ft6 ft6Var, cw1 cw1Var2) {
        this.d = cw1Var;
        this.a = i;
        this.b = ft6Var;
        this.c = cw1Var2;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = es7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            pl.f3(new cr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            es7.f(i3).n(this, i4);
        }
    }
}

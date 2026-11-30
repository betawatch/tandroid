// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dq1 implements hq7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ nr6 b;
    public final /* synthetic */ cv1 c;
    public final /* synthetic */ cv1 d;

    public dq1(cv1 cv1Var, int i, nr6 nr6Var, cv1 cv1Var2) {
        this.d = cv1Var;
        this.a = i;
        this.b = nr6Var;
        this.c = cv1Var2;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = lq7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            hl.e3(new cq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            lq7.f(i3).n(this, i4);
        }
    }
}

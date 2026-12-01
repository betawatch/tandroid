// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pq1 implements jr7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ls6 b;
    public final /* synthetic */ ov1 c;
    public final /* synthetic */ ov1 d;

    public pq1(ov1 ov1Var, int i, ls6 ls6Var, ov1 ov1Var2) {
        this.d = ov1Var;
        this.a = i;
        this.b = ls6Var;
        this.c = ov1Var2;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = nr7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            gl.e3(new oq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            nr7.f(i3).n(this, i4);
        }
    }
}

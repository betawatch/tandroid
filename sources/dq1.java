// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dq1 implements ap7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kq6 b;
    public final /* synthetic */ cv1 c;
    public final /* synthetic */ cv1 d;

    public dq1(cv1 cv1Var, int i, kq6 kq6Var, cv1 cv1Var2) {
        this.d = cv1Var;
        this.a = i;
        this.b = kq6Var;
        this.c = cv1Var2;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ep7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            gl.e3(new cq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ep7.f(i3).n(this, i4);
        }
    }
}

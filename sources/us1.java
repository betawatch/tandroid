// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class us1 implements m28 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z17 b;
    public final /* synthetic */ qx1 c;
    public final /* synthetic */ qx1 d;

    public us1(qx1 qx1Var, int i, z17 z17Var, qx1 qx1Var2) {
        this.d = qx1Var;
        this.a = i;
        this.b = z17Var;
        this.c = qx1Var2;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = q28.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            an.i3(new ts1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            q28.f(i3).n(this, i4);
        }
    }
}

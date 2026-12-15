// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jr1 implements nv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mv6 b;
    public final /* synthetic */ gw1 c;
    public final /* synthetic */ gw1 d;

    public jr1(gw1 gw1Var, int i, mv6 mv6Var, gw1 gw1Var2) {
        this.d = gw1Var;
        this.a = i;
        this.b = mv6Var;
        this.c = gw1Var2;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = rv7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            bm.g3(new ir1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            rv7.f(i3).n(this, i4);
        }
    }
}

// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jr1 implements uv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qv6 b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ yv1 d;

    public jr1(yv1 yv1Var, int i, qv6 qv6Var, yv1 yv1Var2) {
        this.d = yv1Var;
        this.a = i;
        this.b = qv6Var;
        this.c = yv1Var2;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = yv7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            nm.i3(new ir1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            yv7.f(i3).n(this, i4);
        }
    }
}

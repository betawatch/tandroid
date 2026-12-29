// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lr1 implements ax7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ww6 b;
    public final /* synthetic */ yv1 c;
    public final /* synthetic */ yv1 d;

    public lr1(yv1 yv1Var, int i, ww6 ww6Var, yv1 yv1Var2) {
        this.d = yv1Var;
        this.a = i;
        this.b = ww6Var;
        this.c = yv1Var2;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ex7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            nm.i3(new kr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ex7.f(i3).n(this, i4);
        }
    }
}

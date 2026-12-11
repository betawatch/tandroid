// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lr1 implements nu7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ou6 b;
    public final /* synthetic */ hw1 c;
    public final /* synthetic */ hw1 d;

    public lr1(hw1 hw1Var, int i, ou6 ou6Var, hw1 hw1Var2) {
        this.d = hw1Var;
        this.a = i;
        this.b = ou6Var;
        this.c = hw1Var2;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ru7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            am.g3(new kr1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ru7.f(i3).n(this, i4);
        }
    }
}

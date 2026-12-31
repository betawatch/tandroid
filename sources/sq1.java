// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sq1 implements ss7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ jt6 b;
    public final /* synthetic */ wu1 c;
    public final /* synthetic */ wu1 d;

    public sq1(wu1 wu1Var, int i, jt6 jt6Var, wu1 wu1Var2) {
        this.d = wu1Var;
        this.a = i;
        this.b = jt6Var;
        this.c = wu1Var2;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = ws7.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            pm.i3(new rq1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            ws7.f(i3).n(this, i4);
        }
    }
}

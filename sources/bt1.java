// default package

import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bt1 implements f38 {
    public final /* synthetic */ int a;
    public final /* synthetic */ u27 b;
    public final /* synthetic */ yx1 c;
    public final /* synthetic */ yx1 d;

    public bt1(yx1 yx1Var, int i, u27 u27Var, yx1 yx1Var2) {
        this.d = yx1Var;
        this.a = i;
        this.b = u27Var;
        this.c = yx1Var2;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3;
        int i4 = j38.C;
        if (i == i4 && ((Integer) objArr[10]).intValue() == this.a) {
            this.b.run();
            cn.h3(new at1(this.c, i, i2, objArr, (byte) 0), 50L);
            i3 = ((e) this.d).currentAccount;
            j38.f(i3).n(this, i4);
        }
    }
}

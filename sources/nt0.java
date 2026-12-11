// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nt0 implements nu7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ nu7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kt0 d;

    public nt0(long j, nu7[] nu7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = nu7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vn6 vn6Var;
        int i3 = ru7.y0;
        if (i != i3 || (vn6Var = (vn6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (vn6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) vn6Var.f(j);
            nu7[] nu7VarArr = this.b;
            if (nu7VarArr[0] != null) {
                ru7.f(this.c).n(nu7VarArr[0], i3);
                nu7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

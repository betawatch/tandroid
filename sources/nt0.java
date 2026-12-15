// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nt0 implements nv7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ nv7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kt0 d;

    public nt0(long j, nv7[] nv7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = nv7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        to6 to6Var;
        int i3 = rv7.y0;
        if (i != i3 || (to6Var = (to6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (to6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) to6Var.f(j);
            nv7[] nv7VarArr = this.b;
            if (nv7VarArr[0] != null) {
                rv7.f(this.c).n(nv7VarArr[0], i3);
                nv7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

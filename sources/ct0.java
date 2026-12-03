// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ct0 implements zr7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ zr7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zs0 d;

    public ct0(long j, zr7[] zr7VarArr, int i, zs0 zs0Var) {
        this.a = j;
        this.b = zr7VarArr;
        this.c = i;
        this.d = zs0Var;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zl6 zl6Var;
        int i3 = ds7.w0;
        if (i != i3 || (zl6Var = (zl6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (zl6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) zl6Var.f(j);
            zr7[] zr7VarArr = this.b;
            if (zr7VarArr[0] != null) {
                ds7.f(this.c).n(zr7VarArr[0], i3);
                zr7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

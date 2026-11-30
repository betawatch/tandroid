// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class es0 implements ap7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ ap7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ bs0 d;

    public es0(long j, ap7[] ap7VarArr, int i, bs0 bs0Var) {
        this.a = j;
        this.b = ap7VarArr;
        this.c = i;
        this.d = bs0Var;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ej6 ej6Var;
        int i3 = ep7.w0;
        if (i != i3 || (ej6Var = (ej6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (ej6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) ej6Var.f(j);
            ap7[] ap7VarArr = this.b;
            if (ap7VarArr[0] != null) {
                ep7.f(this.c).n(ap7VarArr[0], i3);
                ap7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

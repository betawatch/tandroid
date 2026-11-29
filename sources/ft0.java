// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ft0 implements kp7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ kp7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ct0 d;

    public ft0(long j, kp7[] kp7VarArr, int i, ct0 ct0Var) {
        this.a = j;
        this.b = kp7VarArr;
        this.c = i;
        this.d = ct0Var;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        zj6 zj6Var;
        int i3 = op7.w0;
        if (i != i3 || (zj6Var = (zj6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (zj6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) zj6Var.f(j);
            kp7[] kp7VarArr = this.b;
            if (kp7VarArr[0] != null) {
                op7.f(this.c).n(kp7VarArr[0], i3);
                kp7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

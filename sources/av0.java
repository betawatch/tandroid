// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class av0 implements r28 {
    public final /* synthetic */ long a;
    public final /* synthetic */ r28[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ xu0 d;

    public av0(long j, r28[] r28VarArr, int i, xu0 xu0Var) {
        this.a = j;
        this.b = r28VarArr;
        this.c = i;
        this.d = xu0Var;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        jv6 jv6Var;
        int i3 = v28.y0;
        if (i != i3 || (jv6Var = (jv6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (jv6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) jv6Var.f(j);
            r28[] r28VarArr = this.b;
            if (r28VarArr[0] != null) {
                v28.f(this.c).n(r28VarArr[0], i3);
                r28VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

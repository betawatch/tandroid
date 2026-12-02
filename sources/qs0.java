// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qs0 implements kr7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ kr7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ns0 d;

    public qs0(long j, kr7[] kr7VarArr, int i, ns0 ns0Var) {
        this.a = j;
        this.b = kr7VarArr;
        this.c = i;
        this.d = ns0Var;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        fl6 fl6Var;
        int i3 = or7.w0;
        if (i != i3 || (fl6Var = (fl6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (fl6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) fl6Var.f(j);
            kr7[] kr7VarArr = this.b;
            if (kr7VarArr[0] != null) {
                or7.f(this.c).n(kr7VarArr[0], i3);
                kr7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

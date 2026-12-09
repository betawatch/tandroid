// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nt0 implements zu7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ zu7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kt0 d;

    public nt0(long j, zu7[] zu7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = zu7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wn6 wn6Var;
        int i3 = dv7.y0;
        if (i != i3 || (wn6Var = (wn6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (wn6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) wn6Var.f(j);
            zu7[] zu7VarArr = this.b;
            if (zu7VarArr[0] != null) {
                dv7.f(this.c).n(zu7VarArr[0], i3);
                zu7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

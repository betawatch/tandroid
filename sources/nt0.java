// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nt0 implements qv7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ qv7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ kt0 d;

    public nt0(long j, qv7[] qv7VarArr, int i, kt0 kt0Var) {
        this.a = j;
        this.b = qv7VarArr;
        this.c = i;
        this.d = kt0Var;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wo6 wo6Var;
        int i3 = uv7.y0;
        if (i != i3 || (wo6Var = (wo6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (wo6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) wo6Var.f(j);
            qv7[] qv7VarArr = this.b;
            if (qv7VarArr[0] != null) {
                uv7.f(this.c).n(qv7VarArr[0], i3);
                qv7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

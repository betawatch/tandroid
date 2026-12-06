// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class it0 implements ut7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ ut7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ft0 d;

    public it0(long j, ut7[] ut7VarArr, int i, ft0 ft0Var) {
        this.a = j;
        this.b = ut7VarArr;
        this.c = i;
        this.d = ft0Var;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qm6 qm6Var;
        int i3 = yt7.y0;
        if (i != i3 || (qm6Var = (qm6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (qm6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) qm6Var.f(j);
            ut7[] ut7VarArr = this.b;
            if (ut7VarArr[0] != null) {
                yt7.f(this.c).n(ut7VarArr[0], i3);
                ut7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

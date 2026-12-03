// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dt0 implements as7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ as7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ at0 d;

    public dt0(long j, as7[] as7VarArr, int i, at0 at0Var) {
        this.a = j;
        this.b = as7VarArr;
        this.c = i;
        this.d = at0Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bm6 bm6Var;
        int i3 = es7.w0;
        if (i != i3 || (bm6Var = (bm6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (bm6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) bm6Var.f(j);
            as7[] as7VarArr = this.b;
            if (as7VarArr[0] != null) {
                es7.f(this.c).n(as7VarArr[0], i3);
                as7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

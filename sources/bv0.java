// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bv0 implements f38 {
    public final /* synthetic */ long a;
    public final /* synthetic */ f38[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yu0 d;

    public bv0(long j, f38[] f38VarArr, int i, yu0 yu0Var) {
        this.a = j;
        this.b = f38VarArr;
        this.c = i;
        this.d = yu0Var;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mv6 mv6Var;
        int i3 = j38.y0;
        if (i != i3 || (mv6Var = (mv6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (mv6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) mv6Var.f(j);
            f38[] f38VarArr = this.b;
            if (f38VarArr[0] != null) {
                j38.f(this.c).n(f38VarArr[0], i3);
                f38VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

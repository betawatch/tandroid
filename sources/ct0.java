// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ct0 implements as7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ as7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zs0 d;

    public ct0(long j, as7[] as7VarArr, int i, zs0 zs0Var) {
        this.a = j;
        this.b = as7VarArr;
        this.c = i;
        this.d = zs0Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        am6 am6Var;
        int i3 = es7.w0;
        if (i != i3 || (am6Var = (am6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (am6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) am6Var.f(j);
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

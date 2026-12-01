// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qs0 implements jr7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ jr7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ns0 d;

    public qs0(long j, jr7[] jr7VarArr, int i, ns0 ns0Var) {
        this.a = j;
        this.b = jr7VarArr;
        this.c = i;
        this.d = ns0Var;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gl6 gl6Var;
        int i3 = nr7.w0;
        if (i != i3 || (gl6Var = (gl6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (gl6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) gl6Var.f(j);
            jr7[] jr7VarArr = this.b;
            if (jr7VarArr[0] != null) {
                nr7.f(this.c).n(jr7VarArr[0], i3);
                jr7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

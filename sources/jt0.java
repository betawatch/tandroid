// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jt0 implements tw7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ tw7[] b;
    public final /* synthetic */ int c;
    public final /* synthetic */ gt0 d;

    public jt0(long j, tw7[] tw7VarArr, int i, gt0 gt0Var) {
        this.a = j;
        this.b = tw7VarArr;
        this.c = i;
        this.d = gt0Var;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kp6 kp6Var;
        int i3 = xw7.y0;
        if (i != i3 || (kp6Var = (kp6) objArr[0]) == null) {
            return;
        }
        long j = this.a;
        if (kp6Var.d(j)) {
            TLRPC.WebPage webPage = (TLRPC.WebPage) kp6Var.f(j);
            tw7[] tw7VarArr = this.b;
            if (tw7VarArr[0] != null) {
                xw7.f(this.c).n(tw7VarArr[0], i3);
                tw7VarArr[0] = null;
            }
            if (!(webPage instanceof TLRPC.TL_webPage)) {
                webPage = null;
            }
            this.d.a(webPage);
        }
    }
}

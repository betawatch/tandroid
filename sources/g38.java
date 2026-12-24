// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g38 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ xw7 b;
    public final /* synthetic */ tw7[] c;

    public /* synthetic */ g38(xw7 xw7Var, tw7[] tw7VarArr) {
        this.b = xw7Var;
        this.c = tw7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tw7[] tw7VarArr = this.c;
        xw7 xw7Var = this.b;
        switch (b) {
            case 0:
                tw7 tw7Var = tw7VarArr[0];
                if (tw7Var != null) {
                    xw7Var.n(tw7Var, 1);
                    tw7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(xw7Var, tw7VarArr);
                break;
        }
    }

    public /* synthetic */ g38(tw7[] tw7VarArr, xw7 xw7Var) {
        this.c = tw7VarArr;
        this.b = xw7Var;
    }
}

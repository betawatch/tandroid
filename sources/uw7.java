// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uw7 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ysb d;
    public final /* synthetic */ tw7 e;

    public /* synthetic */ uw7(Context context, int i, ysb ysbVar, tw7 tw7Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = ysbVar;
        this.e = tw7Var;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = tw7Var.j();
                px7.t(this.b, this.c, this.d, j, (String) obj, null);
                break;
            default:
                p31 j2 = tw7Var.j();
                px7.t(this.b, this.c, this.d, j2, (String) obj, null);
                break;
        }
    }
}

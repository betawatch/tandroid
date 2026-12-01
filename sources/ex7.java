// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ex7 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ysb d;
    public final /* synthetic */ tw7 e;
    public final /* synthetic */ Boolean f;

    public /* synthetic */ ex7(Context context, int i, ysb ysbVar, tw7 tw7Var, Boolean bool, byte b) {
        this.a = b;
        this.b = context;
        this.c = i;
        this.d = ysbVar;
        this.e = tw7Var;
        this.f = bool;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        tw7 tw7Var = this.e;
        switch (b) {
            case 0:
                p31 j = tw7Var.j();
                px7.t(this.b, this.c, this.d, j, (String) obj, this.f);
                break;
            case 1:
                p31 j2 = tw7Var.j();
                px7.t(this.b, this.c, this.d, j2, (String) obj, this.f);
                break;
            case 2:
                p31 j3 = tw7Var.j();
                px7.t(this.b, this.c, this.d, j3, (String) obj, this.f);
                break;
            default:
                p31 j4 = tw7Var.j();
                px7.t(this.b, this.c, this.d, j4, (String) obj, this.f);
                break;
        }
    }
}

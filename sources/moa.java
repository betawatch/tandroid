// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class moa implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ tw7 c;
    public final /* synthetic */ View d;

    public /* synthetic */ moa(tw7 tw7Var, View view, int[] iArr, byte b) {
        this.a = b;
        this.c = tw7Var;
        this.d = view;
        this.b = iArr;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        int[] iArr = this.b;
        View view = this.d;
        tw7 tw7Var = this.c;
        switch (b) {
            case 0:
                ((tpa) tw7Var).G0((wpa) view, iArr, f / 1000.0f);
                break;
            default:
                ((bpa) tw7Var).d.G0(view, iArr, f / 1000.0f);
                break;
        }
    }
}

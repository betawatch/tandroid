// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class fab implements tw7 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ry0[] b;

    public fab(boolean[] zArr, ry0[] ry0VarArr) {
        this.a = zArr;
        this.b = ry0VarArr;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ry0 ry0Var;
        if (i == xw7.G3 && this.a[0] && (ry0Var = this.b[0]) != null) {
            ry0Var.dismiss();
        }
    }
}

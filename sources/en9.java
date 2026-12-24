// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class en9 implements tw7 {
    public final /* synthetic */ xw7 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cqc d;

    public en9(xw7 xw7Var, int i, boolean z, cqc cqcVar) {
        this.a = xw7Var;
        this.b = i;
        this.c = z;
        this.d = cqcVar;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, xw7.L3);
        ho9 e0 = ho9.e0(this.b, this.c);
        if (e0 != null) {
            this.d.a(e0);
        }
    }
}

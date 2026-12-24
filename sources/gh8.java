// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class gh8 implements tw7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ tw7[] c;

    public gh8(int i, cqc cqcVar, tw7[] tw7VarArr) {
        this.a = i;
        this.b = cqcVar;
        this.c = tw7VarArr;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.x5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                cqc cqcVar = this.b;
                if (cqcVar != null) {
                    cqcVar.a(iArr);
                }
                xw7.e().n(this.c[0], i3);
            }
        }
    }
}

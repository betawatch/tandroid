// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ea8 implements hq7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ngc b;
    public final /* synthetic */ hq7[] c;

    public ea8(int i, ngc ngcVar, hq7[] hq7VarArr) {
        this.a = i;
        this.b = ngcVar;
        this.c = hq7VarArr;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                ngc ngcVar = this.b;
                if (ngcVar != null) {
                    ngcVar.a(iArr);
                }
                lq7.e().n(this.c[0], i3);
            }
        }
    }
}

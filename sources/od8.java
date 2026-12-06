// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class od8 implements ut7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ mkc b;
    public final /* synthetic */ ut7[] c;

    public od8(int i, mkc mkcVar, ut7[] ut7VarArr) {
        this.a = i;
        this.b = mkcVar;
        this.c = ut7VarArr;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                mkc mkcVar = this.b;
                if (mkcVar != null) {
                    mkcVar.a(iArr);
                }
                yt7.e().n(this.c[0], i3);
            }
        }
    }
}

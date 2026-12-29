// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class eh8 implements ax7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ubf b;
    public final /* synthetic */ ax7[] c;

    public eh8(int i, ubf ubfVar, ax7[] ax7VarArr) {
        this.a = i;
        this.b = ubfVar;
        this.c = ax7VarArr;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                ubf ubfVar = this.b;
                if (ubfVar != null) {
                    ubfVar.a(iArr);
                }
                ex7.e().n(this.c[0], i3);
            }
        }
    }
}

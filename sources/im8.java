// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class im8 implements r18 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yvc b;
    public final /* synthetic */ r18[] c;

    public im8(int i, yvc yvcVar, r18[] r18VarArr) {
        this.a = i;
        this.b = yvcVar;
        this.c = r18VarArr;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                yvc yvcVar = this.b;
                if (yvcVar != null) {
                    yvcVar.a(iArr);
                }
                v18.e().n(this.c[0], i3);
            }
        }
    }
}

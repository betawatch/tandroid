// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qm8 implements m28 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ m28[] c;

    public qm8(int i, ege egeVar, m28[] m28VarArr) {
        this.a = i;
        this.b = egeVar;
        this.c = m28VarArr;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                ege egeVar = this.b;
                if (egeVar != null) {
                    egeVar.a(iArr);
                }
                q28.e().n(this.c[0], i3);
            }
        }
    }
}

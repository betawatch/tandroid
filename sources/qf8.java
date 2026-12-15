// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qf8 implements ov7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zmc b;
    public final /* synthetic */ ov7[] c;

    public qf8(int i, zmc zmcVar, ov7[] ov7VarArr) {
        this.a = i;
        this.b = zmcVar;
        this.c = ov7VarArr;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                zmc zmcVar = this.b;
                if (zmcVar != null) {
                    zmcVar.a(iArr);
                }
                sv7.e().n(this.c[0], i3);
            }
        }
    }
}

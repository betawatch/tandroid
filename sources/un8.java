// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class un8 implements f38 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ f38[] c;

    public un8(int i, kyc kycVar, f38[] f38VarArr) {
        this.a = i;
        this.b = kycVar;
        this.c = f38VarArr;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                kyc kycVar = this.b;
                if (kycVar != null) {
                    kycVar.a(iArr);
                }
                j38.e().n(this.c[0], i3);
            }
        }
    }
}

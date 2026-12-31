// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ic8 implements ss7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ ss7[] c;

    public ic8(int i, yjf yjfVar, ss7[] ss7VarArr) {
        this.a = i;
        this.b = yjfVar;
        this.c = ss7VarArr;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                yjf yjfVar = this.b;
                if (yjfVar != null) {
                    yjfVar.a(iArr);
                }
                ws7.e().n(this.c[0], i3);
            }
        }
    }
}

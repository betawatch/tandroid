// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class jb8 implements kr7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vhc b;
    public final /* synthetic */ kr7[] c;

    public jb8(int i, vhc vhcVar, kr7[] kr7VarArr) {
        this.a = i;
        this.b = vhcVar;
        this.c = kr7VarArr;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.s5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                vhc vhcVar = this.b;
                if (vhcVar != null) {
                    vhcVar.a(iArr);
                }
                or7.e().n(this.c[0], i3);
            }
        }
    }
}

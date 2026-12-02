// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ke8 implements nu7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ xkc b;
    public final /* synthetic */ nu7[] c;

    public ke8(int i, xkc xkcVar, nu7[] nu7VarArr) {
        this.a = i;
        this.b = xkcVar;
        this.c = nu7VarArr;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                xkc xkcVar = this.b;
                if (xkcVar != null) {
                    xkcVar.a(iArr);
                }
                ru7.e().n(this.c[0], i3);
            }
        }
    }
}

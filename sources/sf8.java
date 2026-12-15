// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class sf8 implements qv7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cnc b;
    public final /* synthetic */ qv7[] c;

    public sf8(int i, cnc cncVar, qv7[] qv7VarArr) {
        this.a = i;
        this.b = cncVar;
        this.c = qv7VarArr;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.u5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                cnc cncVar = this.b;
                if (cncVar != null) {
                    cncVar.a(iArr);
                }
                uv7.e().n(this.c[0], i3);
            }
        }
    }
}

// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qn8 implements a38 {
    public final /* synthetic */ int a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ a38[] c;

    public qn8(int i, qhe qheVar, a38[] a38VarArr) {
        this.a = i;
        this.b = qheVar;
        this.c = a38VarArr;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.y5;
        if (i == i3) {
            int intValue = ((Integer) objArr[0]).intValue();
            int[] iArr = (int[]) objArr[2];
            if (intValue == this.a) {
                qhe qheVar = this.b;
                if (qheVar != null) {
                    qheVar.a(iArr);
                }
                e38.e().n(this.c[0], i3);
            }
        }
    }
}

// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f18 implements ege {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ al3 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ f18(boolean[] zArr, int[] iArr, boolean z, al3 al3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = al3Var;
        this.e = z2;
    }

    @Override // ege
    public final void a(Object obj) {
        al3 al3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (al3Var = this.d) == null) {
            return;
        }
        k08 k08Var = (k08) al3Var.b;
        if (k08Var.h) {
            return;
        }
        if (this.e) {
            k08Var.y1(1, true);
        }
        an.i3(new kz7(k08Var, (byte) 4), 150L);
    }
}

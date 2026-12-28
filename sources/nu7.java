// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nu7 implements d8f {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ p77 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ nu7(boolean[] zArr, int[] iArr, boolean z, p77 p77Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = p77Var;
        this.e = z2;
    }

    @Override // d8f
    public final void a(Object obj) {
        p77 p77Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (p77Var = this.d) == null) {
            return;
        }
        st7 st7Var = (st7) p77Var.b;
        if (st7Var.h) {
            return;
        }
        if (this.e) {
            st7Var.y1(1, true);
        }
        nm.i3(new ss7(st7Var, (byte) 4), 150L);
    }
}

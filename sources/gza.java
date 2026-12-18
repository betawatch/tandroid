// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class gza extends bn9 implements bob {
    public int j3;
    public int k3;
    public int l3;
    public int m3;
    public boolean n3;

    @Override // bob
    public final void b(int[] iArr) {
        if (this.n3) {
            iArr[0] = getPaddingTop() - cm.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - cm.M(2.0f)) - this.l3;
            iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.m3;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.j3 = i2;
        this.k3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}

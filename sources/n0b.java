// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class n0b extends oo9 implements tpb {
    public int i3;
    public int j3;
    public int k3;
    public int l3;
    public boolean m3;

    @Override // tpb
    public final void b(int[] iArr) {
        if (this.m3) {
            iArr[0] = getPaddingTop() - an.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - an.M(2.0f)) - this.k3;
            iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.l3;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.i3 = i2;
        this.j3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}

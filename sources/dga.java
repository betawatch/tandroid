// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class dga extends a89 implements u3b {
    public int i3;
    public int j3;
    public int k3;
    public int l3;
    public boolean m3;

    @Override // u3b
    public final void a(int[] iArr) {
        if (this.m3) {
            iArr[0] = getPaddingTop() - pm.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - pm.M(2.0f)) - this.k3;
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

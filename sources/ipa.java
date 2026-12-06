// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ipa extends ce9 implements beb {
    public int g3;
    public int h3;
    public int i3;
    public int j3;
    public boolean k3;

    @Override // beb
    public final void b(int[] iArr) {
        if (this.k3) {
            iArr[0] = getPaddingTop() - ul.M(2.0f);
            iArr[1] = getMeasuredHeight() - getPaddingBottom();
        } else {
            iArr[0] = (getPaddingTop() - ul.M(2.0f)) - this.i3;
            iArr[1] = (getMeasuredHeight() - getPaddingBottom()) - this.j3;
        }
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.g3 = i2;
        this.h3 = i4;
        super.setPadding(i, i2, i3, i4);
    }
}

// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class u4b {
    public final float a;
    public final vub b;
    public final vub c;

    public u4b(float f, String str, CharSequence charSequence) {
        this.b = new vub(str, 12.0f, null);
        this.c = new vub(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

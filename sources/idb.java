// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class idb {
    public final float a;
    public final vmd b;
    public final vmd c;

    public idb(float f, String str, CharSequence charSequence) {
        this.b = new vmd(str, 12.0f, null);
        this.c = new vmd(charSequence, 12.0f, an.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

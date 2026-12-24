// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class neb {
    public final float a;
    public final z4c b;
    public final z4c c;

    public neb(float f, String str, CharSequence charSequence) {
        this.b = new z4c(str, 12.0f, null);
        this.c = new z4c(charSequence, 12.0f, cn.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

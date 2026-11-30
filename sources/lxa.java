// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lxa {
    public final float a;
    public final enb b;
    public final enb c;

    public lxa(float f, String str, CharSequence charSequence) {
        this.b = new enb(str, 12.0f, null);
        this.c = new enb(charSequence, 12.0f, gl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

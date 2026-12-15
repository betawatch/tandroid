// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class t4b {
    public final float a;
    public final tub b;
    public final tub c;

    public t4b(float f, String str, CharSequence charSequence) {
        this.b = new tub(str, 12.0f, null);
        this.c = new tub(charSequence, 12.0f, bm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

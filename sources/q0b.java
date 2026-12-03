// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q0b {
    public final float a;
    public final mqb b;
    public final mqb c;

    public q0b(float f, String str, CharSequence charSequence) {
        this.b = new mqb(str, 12.0f, null);
        this.c = new mqb(charSequence, 12.0f, ol.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class r0b {
    public final float a;
    public final nqb b;
    public final nqb c;

    public r0b(float f, String str, CharSequence charSequence) {
        this.b = new nqb(str, 12.0f, null);
        this.c = new nqb(charSequence, 12.0f, ol.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

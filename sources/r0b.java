// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class r0b {
    public final float a;
    public final nqb b;
    public final nqb c;

    public r0b(float f, String str, CharSequence charSequence) {
        this.b = new nqb(str, 12.0f, null);
        this.c = new nqb(charSequence, 12.0f, pl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

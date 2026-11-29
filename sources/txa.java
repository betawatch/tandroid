// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class txa {
    public final float a;
    public final qnb b;
    public final qnb c;

    public txa(float f, String str, CharSequence charSequence) {
        this.b = new qnb(str, 12.0f, null);
        this.c = new qnb(charSequence, 12.0f, hm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

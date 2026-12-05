// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class e2b {
    public final float a;
    public final asb b;
    public final asb c;

    public e2b(float f, String str, CharSequence charSequence) {
        this.b = new asb(str, 12.0f, null);
        this.c = new asb(charSequence, 12.0f, pl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class heb {
    public final float a;
    public final eod b;
    public final eod c;

    public heb(float f, String str, CharSequence charSequence) {
        this.b = new eod(str, 12.0f, null);
        this.c = new eod(charSequence, 12.0f, an.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

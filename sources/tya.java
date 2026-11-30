// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tya {
    public final float a;
    public final mob b;
    public final mob c;

    public tya(float f, String str, CharSequence charSequence) {
        this.b = new mob(str, 12.0f, null);
        this.c = new mob(charSequence, 12.0f, hl.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

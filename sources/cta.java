// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cta {
    public final float a;
    public final tre b;
    public final tre c;

    public cta(float f, String str, CharSequence charSequence) {
        this.b = new tre(str, 12.0f, null);
        this.c = new tre(charSequence, 12.0f, pm.o());
        this.a = (a() / 2.0f) + f;
    }

    public final float a() {
        return Math.max(this.b.h(), this.c.h());
    }
}

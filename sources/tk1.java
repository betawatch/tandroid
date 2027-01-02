// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tk1 extends rk1 {
    public final char a;
    public final char b;

    public tk1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // vk1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + vk1.d(this.a) + vk1.d(this.b) + "\")";
    }
}

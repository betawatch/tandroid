// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kl1 extends il1 {
    public final char a;
    public final char b;

    public kl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // ml1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + ml1.d(this.a) + ml1.d(this.b) + "\")";
    }
}

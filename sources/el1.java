// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class el1 extends cl1 {
    public final char a;
    public final char b;

    public el1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // gl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + gl1.d(this.a) + gl1.d(this.b) + "\")";
    }
}

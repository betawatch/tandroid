// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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

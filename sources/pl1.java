// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pl1 extends nl1 {
    public final char a;
    public final char b;

    public pl1(char c, char c2) {
        this.a = c;
        this.b = c2;
    }

    @Override // rl1
    public final boolean b(char c) {
        return c == this.a || c == this.b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + rl1.d(this.a) + rl1.d(this.b) + "\")";
    }
}

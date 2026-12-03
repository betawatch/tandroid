// default package

import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class cl1 extends hl1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public cl1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // hl1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((hl1) obj).b(c);
        }
    }

    @Override // hl1
    public final hl1 c() {
        switch (this.a) {
            case 1:
                return (hl1) this.b;
            default:
                return super.c();
        }
    }

    public final String toString() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
                for (char c : (char[]) obj) {
                    sb.append(hl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((hl1) obj) + ".negate()";
        }
    }

    public cl1(hl1 hl1Var) {
        this.b = hl1Var;
    }
}

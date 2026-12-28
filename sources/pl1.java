// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class pl1 extends ul1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public pl1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // ul1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((ul1) obj).b(c);
        }
    }

    @Override // ul1
    public final ul1 c() {
        switch (this.a) {
            case 1:
                return (ul1) this.b;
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
                    sb.append(ul1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((ul1) obj) + ".negate()";
        }
    }

    public pl1(ul1 ul1Var) {
        this.b = ul1Var;
    }
}

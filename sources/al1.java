// default package

import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class al1 extends fl1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public al1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // fl1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((fl1) obj).b(c);
        }
    }

    @Override // fl1
    public final fl1 c() {
        switch (this.a) {
            case 1:
                return (fl1) this.b;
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
                    sb.append(fl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((fl1) obj) + ".negate()";
        }
    }

    public al1(fl1 fl1Var) {
        this.b = fl1Var;
    }
}

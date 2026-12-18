// default package

import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class im1 extends nm1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public im1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // nm1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((nm1) obj).b(c);
        }
    }

    @Override // nm1
    public final nm1 c() {
        switch (this.a) {
            case 1:
                return (nm1) this.b;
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
                    sb.append(nm1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((nm1) obj) + ".negate()";
        }
    }

    public im1(nm1 nm1Var) {
        this.b = nm1Var;
    }
}

// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class an1 extends fn1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public an1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // fn1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((fn1) obj).b(c);
        }
    }

    @Override // fn1
    public final fn1 c() {
        switch (this.a) {
            case 1:
                return (fn1) this.b;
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
                    sb.append(fn1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((fn1) obj) + ".negate()";
        }
    }

    public an1(fn1 fn1Var) {
        this.b = fn1Var;
    }
}

// default package

import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class gn1 extends ln1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public gn1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // ln1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((ln1) obj).b(c);
        }
    }

    @Override // ln1
    public final ln1 c() {
        switch (this.a) {
            case 1:
                return (ln1) this.b;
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
                    sb.append(ln1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((ln1) obj) + ".negate()";
        }
    }

    public gn1(ln1 ln1Var) {
        this.b = ln1Var;
    }
}

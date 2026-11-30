// default package

import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ck1 extends hk1 {
    public final /* synthetic */ byte a = 1;
    public final Object b;

    public ck1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // hk1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((hk1) obj).b(c);
        }
    }

    @Override // hk1
    public final hk1 c() {
        switch (this.a) {
            case 1:
                return (hk1) this.b;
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
                    sb.append(hk1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((hk1) obj) + ".negate()";
        }
    }

    public ck1(hk1 hk1Var) {
        this.b = hk1Var;
    }
}

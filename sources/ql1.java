// default package

import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class ql1 extends vl1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public ql1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // vl1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((vl1) obj).b(c);
        }
    }

    @Override // vl1
    public final vl1 c() {
        switch (this.a) {
            case 1:
                return (vl1) this.b;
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
                    sb.append(vl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((vl1) obj) + ".negate()";
        }
    }

    public ql1(vl1 vl1Var) {
        this.b = vl1Var;
    }
}

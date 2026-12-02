// default package

import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public class ok1 extends tk1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public ok1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // tk1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((tk1) obj).b(c);
        }
    }

    @Override // tk1
    public final tk1 c() {
        switch (this.a) {
            case 1:
                return (tk1) this.b;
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
                    sb.append(tk1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((tk1) obj) + ".negate()";
        }
    }

    public ok1(tk1 tk1Var) {
        this.b = tk1Var;
    }
}

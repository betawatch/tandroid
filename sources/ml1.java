// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class ml1 extends rl1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public ml1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // rl1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((rl1) obj).b(c);
        }
    }

    @Override // rl1
    public final rl1 c() {
        switch (this.a) {
            case 1:
                return (rl1) this.b;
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
                    sb.append(rl1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((rl1) obj) + ".negate()";
        }
    }

    public ml1(rl1 rl1Var) {
        this.b = rl1Var;
    }
}

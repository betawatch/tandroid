// default package

import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class jl1 extends ol1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public jl1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // ol1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((ol1) obj).b(c);
        }
    }

    @Override // ol1
    public final ol1 c() {
        switch (this.a) {
            case 1:
                return (ol1) this.b;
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
                    sb.append(ol1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((ol1) obj) + ".negate()";
        }
    }

    public jl1(ol1 ol1Var) {
        this.b = ol1Var;
    }
}

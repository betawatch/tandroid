// default package

import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class qk1 extends vk1 {
    public final /* synthetic */ byte a = 0;
    public final Object b;

    public qk1(String str) {
        char[] charArray = str.toString().toCharArray();
        this.b = charArray;
        Arrays.sort(charArray);
    }

    @Override // vk1
    public final boolean b(char c) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return Arrays.binarySearch((char[]) obj, c) >= 0;
            default:
                return !((vk1) obj).b(c);
        }
    }

    @Override // vk1
    public final vk1 c() {
        switch (this.a) {
            case 1:
                return (vk1) this.b;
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
                    sb.append(vk1.d(c));
                }
                sb.append("\")");
                return sb.toString();
            default:
                return ((vk1) obj) + ".negate()";
        }
    }

    public qk1(vk1 vk1Var) {
        this.b = vk1Var;
    }
}

// default package

import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class it7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final it7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public it7(String str, int i, int i2, mz3 mz3Var, int i3, it7 it7Var) {
        CharsetEncoder[] charsetEncoderArr = mz3Var.a;
        this.a = i;
        this.b = i2;
        boolean z = i2 == 1 && str.charAt(i) == 65535;
        this.c = z;
        this.d = i3;
        this.e = it7Var;
        int length = z ? 1 : i2 == 2 ? str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length : String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
        length = (it7Var != null ? it7Var.d : 0) != i3 ? length + 3 : length;
        this.f = it7Var != null ? length + it7Var.f : length;
    }
}

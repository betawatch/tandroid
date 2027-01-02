// default package

import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dh7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final dh7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public dh7(String str, int i, int i2, nt3 nt3Var, int i3, dh7 dh7Var) {
        CharsetEncoder[] charsetEncoderArr = nt3Var.a;
        this.a = i;
        this.b = i2;
        boolean z = i2 == 1 && str.charAt(i) == 65535;
        this.c = z;
        this.d = i3;
        this.e = dh7Var;
        int length = z ? 1 : i2 == 2 ? str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length : String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
        length = (dh7Var != null ? dh7Var.d : 0) != i3 ? length + 3 : length;
        this.f = dh7Var != null ? length + dh7Var.f : length;
    }
}

// default package

import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sj7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final sj7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public sj7(String str, int i, int i2, xu3 xu3Var, int i3, sj7 sj7Var) {
        CharsetEncoder[] charsetEncoderArr = xu3Var.a;
        this.a = i;
        this.b = i2;
        boolean z = i2 == 1 && str.charAt(i) == 65535;
        this.c = z;
        this.d = i3;
        this.e = sj7Var;
        int length = z ? 1 : i2 == 2 ? str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length : String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
        length = (sj7Var != null ? sj7Var.d : 0) != i3 ? length + 3 : length;
        this.f = sj7Var != null ? length + sj7Var.f : length;
    }
}

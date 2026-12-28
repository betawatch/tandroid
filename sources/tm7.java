// default package

import java.nio.charset.CharsetEncoder;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tm7 {
    public final int a;
    public final byte b;
    public final boolean c;
    public final int d;
    public final tm7 e;
    public final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public tm7(String str, int i, int i2, mw3 mw3Var, int i3, tm7 tm7Var) {
        CharsetEncoder[] charsetEncoderArr = mw3Var.a;
        this.a = i;
        this.b = i2;
        boolean z = i2 == 1 && str.charAt(i) == 65535;
        this.c = z;
        this.d = i3;
        this.e = tm7Var;
        int length = z ? 1 : i2 == 2 ? str.substring(i, i + 2).getBytes(charsetEncoderArr[i3].charset()).length : String.valueOf(str.charAt(i)).getBytes(charsetEncoderArr[i3].charset()).length;
        length = (tm7Var != null ? tm7Var.d : 0) != i3 ? length + 3 : length;
        this.f = tm7Var != null ? length + tm7Var.f : length;
    }
}

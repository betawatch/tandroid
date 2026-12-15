// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dh0 extends fh0 {
    public final char[] e;

    public dh0(ch0 ch0Var) {
        super(ch0Var, (Character) null);
        this.e = new char[512];
        char[] cArr = ch0Var.b;
        o7f.f(cArr.length == 16);
        for (int i = 0; i < 256; i++) {
            char[] cArr2 = this.e;
            cArr2[i] = cArr[i >>> 4];
            cArr2[i | 256] = cArr[i & 15];
        }
    }

    @Override // fh0
    public final void b(StringBuilder sb, byte[] bArr, int i) {
        o7f.n(0, i, bArr.length);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = bArr[i2] & 255;
            char[] cArr = this.e;
            sb.append(cArr[i3]);
            sb.append(cArr[i3 | 256]);
        }
    }
}

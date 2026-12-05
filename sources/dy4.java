// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dy4 {
    public static final dy4 h = new dy4(4201, TLObject.FLAG_12, 1);
    public static final dy4 i = new dy4(1033, 1024, 1);
    public static final dy4 j = new dy4(67, 64, 1);
    public static final dy4 k = new dy4(19, 16, 1);
    public static final dy4 l = new dy4(rt7.H4, 256, 0);
    public static final dy4 m = new dy4(rt7.X4, 256, 1);
    public final int[] a;
    public final int[] b;
    public final ey4 c;
    public final ey4 d;
    public final short e;
    public final short f;
    public final boolean g;

    /* JADX WARN: Multi-variable type inference failed */
    public dy4(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 <<= 1;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new ey4(this, new int[]{0});
        this.d = new ey4(this, new int[]{1});
    }

    public final ey4 a(int i2, int i3) {
        if (i2 < 0) {
            ab8.i();
            return null;
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new ey4(this, iArr);
    }

    public final int b(int i2) {
        if (i2 == 0) {
            throw new ArithmeticException();
        }
        return this.a[(this.e - this.b[i2]) - 1];
    }

    public final int c(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.b;
        return this.a[(iArr[i2] + iArr[i3]) % (this.e - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + ((int) this.e) + ')';
    }
}

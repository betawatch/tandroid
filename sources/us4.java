// default package

import java.nio.ByteOrder;
import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class us4 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final ts4 k;
    public final ys7 l;

    public us4(int i, byte[] bArr) {
        wg1 wg1Var = new wg1(bArr.length, bArr);
        wg1Var.l(i << 3);
        this.a = wg1Var.f(16);
        this.b = wg1Var.f(16);
        this.c = wg1Var.f(24);
        this.d = wg1Var.f(24);
        int f = wg1Var.f(20);
        this.e = f;
        this.f = d(f);
        this.g = wg1Var.f(3) + 1;
        int f2 = wg1Var.f(5) + 1;
        this.h = f2;
        this.i = a(f2);
        this.j = wg1Var.h(36);
        this.k = null;
        this.l = null;
    }

    public static int a(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 20) {
            return 5;
        }
        if (i != 24) {
            return i != 32 ? -1 : 7;
        }
        return 6;
    }

    public static int d(int i) {
        switch (i) {
            case 8000:
                return 4;
            case mf1.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public final long b() {
        long j = this.j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.e;
    }

    public final bx4 c(byte[] bArr, ys7 ys7Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        ys7 ys7Var2 = this.l;
        if (ys7Var2 != null) {
            ys7Var = ys7Var2.b(ys7Var);
        }
        ax4 ax4Var = new ax4();
        ax4Var.s = ht7.n("audio/flac");
        ax4Var.t = i;
        ax4Var.M = this.g;
        ax4Var.O = this.e;
        String str = ufe.a;
        ax4Var.P = ufe.H(this.h, ByteOrder.LITTLE_ENDIAN);
        ax4Var.v = Collections.singletonList(bArr);
        ax4Var.l = ys7Var;
        return new bx4(ax4Var);
    }

    public us4(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, ts4 ts4Var, ys7 ys7Var) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = d(i5);
        this.g = i6;
        this.h = i7;
        this.i = a(i7);
        this.j = j;
        this.k = ts4Var;
        this.l = ys7Var;
    }
}

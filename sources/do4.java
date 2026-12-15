// default package

import java.nio.ByteOrder;
import java.util.Collections;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class do4 {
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
    public final u37 k;
    public final km7 l;

    public do4(int i, byte[] bArr) {
        nf1 nf1Var = new nf1(bArr.length, bArr);
        nf1Var.l(i << 3);
        this.a = nf1Var.f(16);
        this.b = nf1Var.f(16);
        this.c = nf1Var.f(24);
        this.d = nf1Var.f(24);
        int f = nf1Var.f(20);
        this.e = f;
        this.f = d(f);
        this.g = nf1Var.f(3) + 1;
        int f2 = nf1Var.f(5) + 1;
        this.h = f2;
        this.i = a(f2);
        this.j = nf1Var.h(36);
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
            case ce1.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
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

    public final hs4 c(byte[] bArr, km7 km7Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        km7 km7Var2 = this.l;
        if (km7Var2 != null) {
            km7Var = km7Var2.b(km7Var);
        }
        gs4 gs4Var = new gs4();
        gs4Var.s = tm7.n("audio/flac");
        gs4Var.t = i;
        gs4Var.M = this.g;
        gs4Var.O = this.e;
        String str = nmc.a;
        gs4Var.P = nmc.F(this.h, ByteOrder.LITTLE_ENDIAN);
        gs4Var.v = Collections.singletonList(bArr);
        gs4Var.l = km7Var;
        return new hs4(gs4Var);
    }

    public do4(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, u37 u37Var, km7 km7Var) {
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
        this.k = u37Var;
        this.l = km7Var;
    }
}

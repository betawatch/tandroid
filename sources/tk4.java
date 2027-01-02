// default package

import java.nio.ByteOrder;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tk4 {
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
    public final cu3 k;
    public final tg7 l;

    public tk4(int i, byte[] bArr) {
        ue1 ue1Var = new ue1(bArr.length, bArr);
        ue1Var.l(i << 3);
        this.a = ue1Var.f(16);
        this.b = ue1Var.f(16);
        this.c = ue1Var.f(24);
        this.d = ue1Var.f(24);
        int f = ue1Var.f(20);
        this.e = f;
        this.f = d(f);
        this.g = ue1Var.f(3) + 1;
        int f2 = ue1Var.f(5) + 1;
        this.h = f2;
        this.i = a(f2);
        this.j = ue1Var.h(36);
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
            case kd1.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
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

    public final wo4 c(byte[] bArr, tg7 tg7Var) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.d;
        if (i <= 0) {
            i = -1;
        }
        tg7 tg7Var2 = this.l;
        if (tg7Var2 != null) {
            tg7Var = tg7Var2.b(tg7Var);
        }
        vo4 vo4Var = new vo4();
        vo4Var.s = ch7.n("audio/flac");
        vo4Var.t = i;
        vo4Var.M = this.g;
        vo4Var.O = this.e;
        String str = ojf.a;
        vo4Var.P = ojf.H(this.h, ByteOrder.LITTLE_ENDIAN);
        vo4Var.v = Collections.singletonList(bArr);
        vo4Var.l = tg7Var;
        return new wo4(vo4Var);
    }

    public tk4(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, cu3 cu3Var, tg7 tg7Var) {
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
        this.k = cu3Var;
        this.l = tg7Var;
    }
}

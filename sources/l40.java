// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class l40 {
    public final k40 a;
    public final int b;
    public final m25 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public l40(AudioTrack audioTrack, m25 m25Var) {
        this.a = new k40(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = m25Var;
        a(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        if (i == 0) {
            this.g = 0L;
            this.h = -1L;
            this.i = -9223372036854775807L;
            this.e = System.nanoTime() / 1000;
            this.f = 10000;
            return;
        }
        if (i == 1) {
            this.f = 10000;
            return;
        }
        if (i == 2 || i == 3) {
            this.f = 10000000;
        } else if (i == 4) {
            this.f = 500000;
        } else {
            qmb.c();
        }
    }
}

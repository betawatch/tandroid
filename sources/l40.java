// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class l40 {
    public final k40 a;
    public final int b;
    public final l25 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public l40(AudioTrack audioTrack, l25 l25Var) {
        this.a = new k40(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = l25Var;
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
            rmb.c();
        }
    }
}

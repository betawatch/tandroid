// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class e60 {
    public final d60 a;
    public final int b;
    public final pp6 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public e60(AudioTrack audioTrack, pp6 pp6Var) {
        this.a = new d60(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = pp6Var;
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
            vce.a();
        }
    }
}

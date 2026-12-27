// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t60 {
    public final s60 a;
    public final int b;
    public final kb5 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public t60(AudioTrack audioTrack, kb5 kb5Var) {
        this.a = new s60(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = kb5Var;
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
            dld.a();
        }
    }
}

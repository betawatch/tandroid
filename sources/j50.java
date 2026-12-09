// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j50 {
    public final i50 a;
    public final int b;
    public final a55 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public j50(AudioTrack audioTrack, a55 a55Var) {
        this.a = new i50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = a55Var;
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
            bqb.b();
        }
    }
}

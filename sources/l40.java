// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

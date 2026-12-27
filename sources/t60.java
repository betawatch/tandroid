// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t60 {
    public final s60 a;
    public final int b;
    public final jb5 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public t60(AudioTrack audioTrack, jb5 jb5Var) {
        this.a = new s60(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = jb5Var;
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
            ujd.a();
        }
    }
}

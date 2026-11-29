// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b50 {
    public final a50 a;
    public final int b;
    public final p15 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public b50(AudioTrack audioTrack, p15 p15Var) {
        this.a = new a50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = p15Var;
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
            okb.c();
        }
    }
}

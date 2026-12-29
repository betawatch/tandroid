// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e60 {
    public final d60 a;
    public final int b;
    public final kq6 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public e60(AudioTrack audioTrack, kq6 kq6Var) {
        this.a = new d60(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = kq6Var;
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
            rfe.a();
        }
    }
}

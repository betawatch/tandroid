// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e50 {
    public final d50 a;
    public final int b;
    public final v35 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public e50(AudioTrack audioTrack, v35 v35Var) {
        this.a = new d50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = v35Var;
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
            fpb.b();
        }
    }
}

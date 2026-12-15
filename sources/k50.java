// default package

import android.media.AudioTrack;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k50 {
    public final j50 a;
    public final int b;
    public final pv2 c;
    public byte d;
    public long e;
    public int f;
    public long g;
    public long h;
    public long i;

    public k50(AudioTrack audioTrack, pv2 pv2Var) {
        this.a = new j50(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = pv2Var;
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
            irb.a();
        }
    }
}

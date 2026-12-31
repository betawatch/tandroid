package androidx.media3.effect;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {
    public ScheduledExecutorService a;
    public nw3 b;
    public qi c;
    public byte d;
    public boolean e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public ef3 build() {
        return new ef3(!this.f, this.b, this.a, this.c, this.d, this.e, this.g, this.h);
    }

    public DefaultVideoFrameProcessor$Factory$Builder setEnableReplayableCache(boolean z) {
        this.e = z;
        return this;
    }
}

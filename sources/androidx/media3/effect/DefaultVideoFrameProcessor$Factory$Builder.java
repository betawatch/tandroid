package androidx.media3.effect;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {
    public ScheduledExecutorService a;
    public jf4 b;
    public oi c;
    public byte d;
    public boolean e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public ug3 build() {
        return new ug3(!this.f, this.b, this.a, this.c, this.d, this.e, this.g, this.h);
    }

    public DefaultVideoFrameProcessor$Factory$Builder setEnableReplayableCache(boolean z) {
        this.e = z;
        return this;
    }
}

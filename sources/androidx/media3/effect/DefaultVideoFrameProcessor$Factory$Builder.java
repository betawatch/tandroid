package androidx.media3.effect;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {
    public ScheduledExecutorService a;
    public kf4 b;
    public oi c;
    public byte d;
    public boolean e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public vg3 build() {
        return new vg3(!this.f, this.b, this.a, this.c, this.d, this.e, this.g, this.h);
    }

    public DefaultVideoFrameProcessor$Factory$Builder setEnableReplayableCache(boolean z) {
        this.e = z;
        return this;
    }
}

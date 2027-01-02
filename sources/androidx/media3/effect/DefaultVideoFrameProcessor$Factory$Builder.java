package androidx.media3.effect;

import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class DefaultVideoFrameProcessor$Factory$Builder {
    public ScheduledExecutorService a;
    public nf3 b;
    public ri c;
    public byte d;
    public boolean e;
    public boolean f = true;
    public boolean g = true;
    public boolean h = true;

    public ae3 build() {
        return new ae3(!this.f, this.b, this.a, this.c, this.d, this.e, this.g, this.h);
    }

    public DefaultVideoFrameProcessor$Factory$Builder setEnableReplayableCache(boolean z) {
        this.e = z;
        return this;
    }
}

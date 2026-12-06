// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lob implements ar6 {
    public final MediaCodec a;
    public final wm6 b;

    public lob(MediaCodec mediaCodec, wm6 wm6Var) {
        this.a = mediaCodec;
        this.b = wm6Var;
        if (Build.VERSION.SDK_INT < 35 || wm6Var == null) {
            return;
        }
        wm6Var.a(mediaCodec);
    }

    @Override // ar6
    public final void a(int i, j63 j63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, j63Var.i, j, i2);
    }

    @Override // ar6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // ar6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // ar6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // ar6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // ar6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // ar6
    public final void flush() {
        this.a.flush();
    }

    @Override // ar6
    public final boolean g(pm4 pm4Var) {
        return false;
    }

    @Override // ar6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // ar6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // ar6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // ar6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // ar6
    public final void i(dzb dzbVar) {
        dzbVar.run();
    }

    @Override // ar6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // ar6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // ar6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // ar6
    public final void m(rr6 rr6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new hy(this, rr6Var, (byte) 1), handler);
    }

    @Override // ar6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // ar6
    public final void release() {
        wm6 wm6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && wm6Var != null) {
                wm6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && wm6Var != null) {
                wm6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // ar6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

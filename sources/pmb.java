// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pmb implements hq6 {
    public final MediaCodec a;
    public final fm6 b;

    public pmb(MediaCodec mediaCodec, fm6 fm6Var) {
        this.a = mediaCodec;
        this.b = fm6Var;
        if (Build.VERSION.SDK_INT < 35 || fm6Var == null) {
            return;
        }
        fm6Var.a(mediaCodec);
    }

    @Override // hq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, f63Var.i, j, i2);
    }

    @Override // hq6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // hq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // hq6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // hq6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // hq6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // hq6
    public final void flush() {
        this.a.flush();
    }

    @Override // hq6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // hq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // hq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // hq6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // hq6
    public final void h(fxb fxbVar) {
        fxbVar.run();
    }

    @Override // hq6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // hq6
    public final boolean j(zo3 zo3Var) {
        return false;
    }

    @Override // hq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // hq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // hq6
    public final void m(yq6 yq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ay(this, yq6Var, (byte) 1), handler);
    }

    @Override // hq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // hq6
    public final void release() {
        fm6 fm6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && fm6Var != null) {
                fm6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && fm6Var != null) {
                fm6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // hq6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

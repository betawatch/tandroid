// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class qmb implements jq6 {
    public final MediaCodec a;
    public final hm6 b;

    public qmb(MediaCodec mediaCodec, hm6 hm6Var) {
        this.a = mediaCodec;
        this.b = hm6Var;
        if (Build.VERSION.SDK_INT < 35 || hm6Var == null) {
            return;
        }
        hm6Var.a(mediaCodec);
    }

    @Override // jq6
    public final void a(int i, g63 g63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, g63Var.i, j, i2);
    }

    @Override // jq6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // jq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // jq6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // jq6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // jq6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // jq6
    public final void flush() {
        this.a.flush();
    }

    @Override // jq6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // jq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // jq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // jq6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // jq6
    public final void h(fxb fxbVar) {
        fxbVar.run();
    }

    @Override // jq6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // jq6
    public final boolean j(ap3 ap3Var) {
        return false;
    }

    @Override // jq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // jq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // jq6
    public final void m(ar6 ar6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new cy(this, ar6Var, (byte) 1), handler);
    }

    @Override // jq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // jq6
    public final void release() {
        hm6 hm6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && hm6Var != null) {
                hm6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && hm6Var != null) {
                hm6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // jq6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

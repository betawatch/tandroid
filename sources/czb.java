// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class czb implements zy6 {
    public final MediaCodec a;
    public final iu6 b;

    public czb(MediaCodec mediaCodec, iu6 iu6Var) {
        this.a = mediaCodec;
        this.b = iu6Var;
        if (Build.VERSION.SDK_INT < 35 || iu6Var == null) {
            return;
        }
        iu6Var.a(mediaCodec);
    }

    @Override // zy6
    public final void c(int i, e83 e83Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, e83Var.i, j, i2);
    }

    @Override // zy6
    public final void f(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // zy6
    public final void flush() {
        this.a.flush();
    }

    @Override // zy6
    public final void g(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // zy6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // zy6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // zy6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // zy6
    public final void h() {
        this.a.detachOutputSurface();
    }

    @Override // zy6
    public final boolean i(kn4 kn4Var) {
        return false;
    }

    @Override // zy6
    public final void j(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // zy6
    public final int k() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // zy6
    public final int l(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // zy6
    public final void m(z9c z9cVar) {
        z9cVar.run();
    }

    @Override // zy6
    public final void n(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // zy6
    public final void o(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // zy6
    public final void p(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // zy6
    public final void q(qz6 qz6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ry(this, qz6Var, (byte) 1), handler);
    }

    @Override // zy6
    public final void r(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // zy6
    public final void release() {
        iu6 iu6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && iu6Var != null) {
                iu6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && iu6Var != null) {
                iu6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // zy6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

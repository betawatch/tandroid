// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class htb implements gu6 {
    public final MediaCodec a;
    public final qp6 b;

    public htb(MediaCodec mediaCodec, qp6 qp6Var) {
        this.a = mediaCodec;
        this.b = qp6Var;
        if (Build.VERSION.SDK_INT < 35 || qp6Var == null) {
            return;
        }
        qp6Var.a(mediaCodec);
    }

    @Override // gu6
    public final void e(int i, w63 w63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, w63Var.i, j, i2);
    }

    @Override // gu6
    public final void f(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // gu6
    public final void flush() {
        this.a.flush();
    }

    @Override // gu6
    public final void g(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // gu6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // gu6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // gu6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // gu6
    public final void h() {
        this.a.detachOutputSurface();
    }

    @Override // gu6
    public final boolean i(zd3 zd3Var) {
        return false;
    }

    @Override // gu6
    public final void j(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // gu6
    public final int k() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // gu6
    public final int l(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // gu6
    public final void m(e4c e4cVar) {
        e4cVar.run();
    }

    @Override // gu6
    public final void n(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // gu6
    public final void o(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // gu6
    public final void p(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // gu6
    public final void q(wu6 wu6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, wu6Var, (byte) 1), handler);
    }

    @Override // gu6
    public final void r(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // gu6
    public final void release() {
        qp6 qp6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && qp6Var != null) {
                qp6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && qp6Var != null) {
                qp6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // gu6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

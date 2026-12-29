// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hrb implements lu6 {
    public final MediaCodec a;
    public final yp6 b;

    public hrb(MediaCodec mediaCodec, yp6 yp6Var) {
        this.a = mediaCodec;
        this.b = yp6Var;
        if (Build.VERSION.SDK_INT < 35 || yp6Var == null) {
            return;
        }
        yp6Var.a(mediaCodec);
    }

    @Override // lu6
    public final void d(int i, e63 e63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, e63Var.i, j, i2);
    }

    @Override // lu6
    public final void e(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // lu6
    public final void f(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // lu6
    public final void flush() {
        this.a.flush();
    }

    @Override // lu6
    public final void g() {
        this.a.detachOutputSurface();
    }

    @Override // lu6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // lu6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // lu6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // lu6
    public final boolean h(be3 be3Var) {
        return false;
    }

    @Override // lu6
    public final void i(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // lu6
    public final int j() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // lu6
    public final int k(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // lu6
    public final void l(ipe ipeVar) {
        ipeVar.run();
    }

    @Override // lu6
    public final void m(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // lu6
    public final void n(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // lu6
    public final void o(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // lu6
    public final void p(cv6 cv6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new az(this, cv6Var, (byte) 1), handler);
    }

    @Override // lu6
    public final void q(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // lu6
    public final void release() {
        yp6 yp6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && yp6Var != null) {
                yp6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && yp6Var != null) {
                yp6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // lu6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

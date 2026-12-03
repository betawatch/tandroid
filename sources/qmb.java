// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qmb implements iq6 {
    public final MediaCodec a;
    public final gm6 b;

    public qmb(MediaCodec mediaCodec, gm6 gm6Var) {
        this.a = mediaCodec;
        this.b = gm6Var;
        if (Build.VERSION.SDK_INT < 35 || gm6Var == null) {
            return;
        }
        gm6Var.a(mediaCodec);
    }

    @Override // iq6
    public final void a(int i, f63 f63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, f63Var.i, j, i2);
    }

    @Override // iq6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // iq6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // iq6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // iq6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // iq6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // iq6
    public final void flush() {
        this.a.flush();
    }

    @Override // iq6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // iq6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // iq6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // iq6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // iq6
    public final void h(gxb gxbVar) {
        gxbVar.run();
    }

    @Override // iq6
    public final void i(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // iq6
    public final boolean j(zo3 zo3Var) {
        return false;
    }

    @Override // iq6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // iq6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // iq6
    public final void m(zq6 zq6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ay(this, zq6Var, (byte) 1), handler);
    }

    @Override // iq6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // iq6
    public final void release() {
        gm6 gm6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && gm6Var != null) {
                gm6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && gm6Var != null) {
                gm6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // iq6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

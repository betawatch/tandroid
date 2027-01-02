// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class oeb implements io6 {
    public final MediaCodec a;
    public final dk6 b;

    public oeb(MediaCodec mediaCodec, dk6 dk6Var) {
        this.a = mediaCodec;
        this.b = dk6Var;
        if (Build.VERSION.SDK_INT < 35 || dk6Var == null) {
            return;
        }
        dk6Var.a(mediaCodec);
    }

    @Override // io6
    public final void c(int i, m33 m33Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, m33Var.i, j, i2);
    }

    @Override // io6
    public final void d(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // io6
    public final void e(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // io6
    public final void f() {
        this.a.detachOutputSurface();
    }

    @Override // io6
    public final void flush() {
        this.a.flush();
    }

    @Override // io6
    public final void g(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // io6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // io6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // io6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // io6
    public final int h() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // io6
    public final int i(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // io6
    public final boolean j(se3 se3Var) {
        return false;
    }

    @Override // io6
    public final void k(iye iyeVar) {
        iyeVar.run();
    }

    @Override // io6
    public final void l(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // io6
    public final void m(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // io6
    public final void n(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // io6
    public final void o(zo6 zo6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new vy(this, zo6Var, (byte) 1), handler);
    }

    @Override // io6
    public final void p(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // io6
    public final void release() {
        dk6 dk6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && dk6Var != null) {
                dk6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && dk6Var != null) {
                dk6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // io6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

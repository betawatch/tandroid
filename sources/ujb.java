// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ujb implements ho6 {
    public final MediaCodec a;
    public final fk6 b;

    public ujb(MediaCodec mediaCodec, fk6 fk6Var) {
        this.a = mediaCodec;
        this.b = fk6Var;
        if (Build.VERSION.SDK_INT < 35 || fk6Var == null) {
            return;
        }
        fk6Var.a(mediaCodec);
    }

    @Override // ho6
    public final void a(int i, n53 n53Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, n53Var.i, j, i2);
    }

    @Override // ho6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // ho6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // ho6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // ho6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // ho6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // ho6
    public final void flush() {
        this.a.flush();
    }

    @Override // ho6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // ho6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // ho6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // ho6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // ho6
    public final boolean h(a54 a54Var) {
        return false;
    }

    @Override // ho6
    public final void i(lub lubVar) {
        lubVar.run();
    }

    @Override // ho6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // ho6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // ho6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // ho6
    public final void m(zo6 zo6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new py(this, zo6Var, (byte) 1), handler);
    }

    @Override // ho6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // ho6
    public final void release() {
        fk6 fk6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && fk6Var != null) {
                fk6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && fk6Var != null) {
                fk6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // ho6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

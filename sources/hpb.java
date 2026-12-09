// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class hpb implements fs6 {
    public final MediaCodec a;
    public final co6 b;

    public hpb(MediaCodec mediaCodec, co6 co6Var) {
        this.a = mediaCodec;
        this.b = co6Var;
        if (Build.VERSION.SDK_INT < 35 || co6Var == null) {
            return;
        }
        co6Var.a(mediaCodec);
    }

    @Override // fs6
    public final void a(int i, p63 p63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, p63Var.i, j, i2);
    }

    @Override // fs6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // fs6
    public final boolean c(cv4 cv4Var) {
        return false;
    }

    @Override // fs6
    public final void d(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // fs6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // fs6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // fs6
    public final void flush() {
        this.a.flush();
    }

    @Override // fs6
    public final int g() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // fs6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // fs6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // fs6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // fs6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // fs6
    public final void i(xzb xzbVar) {
        xzbVar.run();
    }

    @Override // fs6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // fs6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // fs6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // fs6
    public final void m(ws6 ws6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, ws6Var, (byte) 1), handler);
    }

    @Override // fs6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // fs6
    public final void release() {
        co6 co6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && co6Var != null) {
                co6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && co6Var != null) {
                co6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // fs6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

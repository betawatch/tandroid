// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kjb implements on6 {
    public final MediaCodec a;
    public final kj6 b;

    public kjb(MediaCodec mediaCodec, kj6 kj6Var) {
        this.a = mediaCodec;
        this.b = kj6Var;
        if (Build.VERSION.SDK_INT < 35 || kj6Var == null) {
            return;
        }
        kj6Var.a(mediaCodec);
    }

    @Override // on6
    public final void a(int i, p43 p43Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, p43Var.i, j, i2);
    }

    @Override // on6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // on6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // on6
    public final boolean d(jj3 jj3Var) {
        return false;
    }

    @Override // on6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // on6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // on6
    public final void flush() {
        this.a.flush();
    }

    @Override // on6
    public final int g() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // on6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // on6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // on6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // on6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // on6
    public final void i(ztb ztbVar) {
        ztbVar.run();
    }

    @Override // on6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // on6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // on6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // on6
    public final void m(fo6 fo6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ox(this, fo6Var, (byte) 1), handler);
    }

    @Override // on6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // on6
    public final void release() {
        kj6 kj6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && kj6Var != null) {
                kj6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && kj6Var != null) {
                kj6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // on6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

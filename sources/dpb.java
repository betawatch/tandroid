// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dpb implements es6 {
    public final MediaCodec a;
    public final bo6 b;

    public dpb(MediaCodec mediaCodec, bo6 bo6Var) {
        this.a = mediaCodec;
        this.b = bo6Var;
        if (Build.VERSION.SDK_INT < 35 || bo6Var == null) {
            return;
        }
        bo6Var.a(mediaCodec);
    }

    @Override // es6
    public final void a(int i, n63 n63Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, n63Var.i, j, i2);
    }

    @Override // es6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // es6
    public final boolean c(av4 av4Var) {
        return false;
    }

    @Override // es6
    public final void d(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // es6
    public final void e() {
        this.a.detachOutputSurface();
    }

    @Override // es6
    public final void f(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // es6
    public final void flush() {
        this.a.flush();
    }

    @Override // es6
    public final int g() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // es6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // es6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // es6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // es6
    public final int h(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // es6
    public final void i(szb szbVar) {
        szbVar.run();
    }

    @Override // es6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // es6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // es6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // es6
    public final void m(vs6 vs6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ly(this, vs6Var, (byte) 1), handler);
    }

    @Override // es6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // es6
    public final void release() {
        bo6 bo6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && bo6Var != null) {
                bo6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && bo6Var != null) {
                bo6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // es6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

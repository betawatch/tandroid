// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rkb implements qo6 {
    public final MediaCodec a;
    public final ok6 b;

    public rkb(MediaCodec mediaCodec, ok6 ok6Var) {
        this.a = mediaCodec;
        this.b = ok6Var;
        if (Build.VERSION.SDK_INT < 35 || ok6Var == null) {
            return;
        }
        ok6Var.a(mediaCodec);
    }

    @Override // qo6
    public final void a(int i, r43 r43Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, r43Var.i, j, i2);
    }

    @Override // qo6
    public final void b(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // qo6
    public final void c(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // qo6
    public final void d() {
        this.a.detachOutputSurface();
    }

    @Override // qo6
    public final void e(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // qo6
    public final int f() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // qo6
    public final void flush() {
        this.a.flush();
    }

    @Override // qo6
    public final int g(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // qo6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // qo6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // qo6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // qo6
    public final boolean h(h44 h44Var) {
        return false;
    }

    @Override // qo6
    public final void i(gvb gvbVar) {
        gvbVar.run();
    }

    @Override // qo6
    public final void j(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // qo6
    public final void k(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // qo6
    public final void l(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // qo6
    public final void m(ip6 ip6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new ox(this, ip6Var, (byte) 1), handler);
    }

    @Override // qo6
    public final void n(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }

    @Override // qo6
    public final void release() {
        ok6 ok6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && ok6Var != null) {
                ok6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && ok6Var != null) {
                ok6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // qo6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }
}

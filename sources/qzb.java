// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qzb implements oz6 {
    public final MediaCodec a;
    public final jv6 b;

    public qzb(MediaCodec mediaCodec, jv6 jv6Var) {
        this.a = mediaCodec;
        this.b = jv6Var;
        if (Build.VERSION.SDK_INT < 35 || jv6Var == null) {
            return;
        }
        jv6Var.a(mediaCodec);
    }

    @Override // oz6
    public final void c(int i, y83 y83Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, y83Var.i, j, i2);
    }

    @Override // oz6
    public final void flush() {
        this.a.flush();
    }

    @Override // oz6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // oz6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // oz6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // oz6
    public final void h(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // oz6
    public final void i(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // oz6
    public final void j() {
        this.a.detachOutputSurface();
    }

    @Override // oz6
    public final void k(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // oz6
    public final int l() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // oz6
    public final int m(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // oz6
    public final boolean n(gk3 gk3Var) {
        return false;
    }

    @Override // oz6
    public final void o(vtd vtdVar) {
        vtdVar.run();
    }

    @Override // oz6
    public final void p(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // oz6
    public final void q(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // oz6
    public final void r(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // oz6
    public final void release() {
        jv6 jv6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && jv6Var != null) {
                jv6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && jv6Var != null) {
                jv6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // oz6
    public final void s(f07 f07Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new pz(this, f07Var, (byte) 1), handler);
    }

    @Override // oz6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // oz6
    public final void t(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}

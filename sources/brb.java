// default package

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class brb implements et6 {
    public final MediaCodec a;
    public final cp6 b;

    public brb(MediaCodec mediaCodec, cp6 cp6Var) {
        this.a = mediaCodec;
        this.b = cp6Var;
        if (Build.VERSION.SDK_INT < 35 || cp6Var == null) {
            return;
        }
        cp6Var.a(mediaCodec);
    }

    @Override // et6
    public final void e(int i, b73 b73Var, long j, int i2) {
        this.a.queueSecureInputBuffer(i, 0, b73Var.i, j, i2);
    }

    @Override // et6
    public final void flush() {
        this.a.flush();
    }

    @Override // et6
    public final ByteBuffer getInputBuffer(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // et6
    public final ByteBuffer getOutputBuffer(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // et6
    public final MediaFormat getOutputFormat() {
        return this.a.getOutputFormat();
    }

    @Override // et6
    public final void j(int i, int i2, int i3, long j) {
        this.a.queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // et6
    public final void k(int i) {
        this.a.releaseOutputBuffer(i, false);
    }

    @Override // et6
    public final void l() {
        this.a.detachOutputSurface();
    }

    @Override // et6
    public final void m(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // et6
    public final int n() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // et6
    public final int o(MediaCodec.BufferInfo bufferInfo) {
        int dequeueOutputBuffer;
        do {
            dequeueOutputBuffer = this.a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (dequeueOutputBuffer == -3);
        return dequeueOutputBuffer;
    }

    @Override // et6
    public final boolean p(w64 w64Var) {
        return false;
    }

    @Override // et6
    public final void q(u1c u1cVar) {
        u1cVar.run();
    }

    @Override // et6
    public final void r(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // et6
    public final void release() {
        cp6 cp6Var = this.b;
        MediaCodec mediaCodec = this.a;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                mediaCodec.stop();
            }
            if (i >= 35 && cp6Var != null) {
                cp6Var.c(mediaCodec);
            }
            mediaCodec.release();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && cp6Var != null) {
                cp6Var.c(mediaCodec);
            }
            mediaCodec.release();
            throw th;
        }
    }

    @Override // et6
    public final void s(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // et6
    public final void setParameters(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // et6
    public final void t(ArrayList arrayList) {
        this.a.subscribeToVendorParameters(arrayList);
    }

    @Override // et6
    public final void u(vt6 vt6Var, Handler handler) {
        this.a.setOnFrameRenderedListener(new my(this, vt6Var, (byte) 1), handler);
    }

    @Override // et6
    public final void v(ArrayList arrayList) {
        this.a.unsubscribeFromVendorParameters(arrayList);
    }
}
